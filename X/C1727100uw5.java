package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;

/* renamed from: X.0uw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727100uw5 {
    public static final C1727100uw5 LIZ = new C1727100uw5();

    public static boolean LIZIZ(Message message) {
        BaseContent baseContent;
        C581230MkA c581230MkA;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (IMExtensionsKt.isNonNullOrEmpty(message.getExt().get("s:invisible")) || IMExtensionsKt.isNonNullOrEmpty(message.getExt().get("s:visible")) || CommonExtKt.LJJJI(message) || C577270Mdm.LJ(message)) {
            return true;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        Object contentObj = message.getContentObj();
        if (contentObj instanceof BaseContent) {
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        stateHelper.getClass();
        C581130Mk0 c581130Mk0LJ = StateHelper.LJ(message, baseContent, false, true);
        if (c581130Mk0LJ != null && (c581230MkA = c581130Mk0LJ.LIZ) != null && (charSequence = c581230MkA.LIZ) != null && charSequence.length() != 0) {
            return true;
        }
        return false;
    }

    public static void LIZJ(Message message) {
        String string;
        String str;
        Object contentObj = message.getContentObj();
        if (contentObj != null) {
            if (!(contentObj instanceof TextContent)) {
                contentObj = null;
            }
            TextContent textContent = (TextContent) contentObj;
            if (textContent != null && textContent.getText() != null) {
                StringBuilder sb = new StringBuilder(textContent.getText());
                ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
                boolean z = false;
                if (richTextInfos != null) {
                    Iterator<RichTextInfo> it = richTextInfos.iterator();
                    while (it.hasNext()) {
                        RichTextInfo next = it.next();
                        HashMap<String, String> info = next.getInfo();
                        if (info != null) {
                            str = info.get("uid");
                        } else {
                            str = null;
                        }
                        if (IMExtensionsKt.isNonNullOrEmpty(str) && sb.charAt(next.getLocation()) == '@') {
                            int location = next.getLocation() + next.getLength();
                            for (int location2 = next.getLocation() + 1; location2 < location; location2++) {
                                if (!CharsKt__CharJVMKt.isWhitespace(sb.charAt(location2))) {
                                    sb.setCharAt(location2, 'x');
                                    z = true;
                                }
                            }
                        }
                    }
                    if (z && (string = sb.toString()) != null) {
                        TextContent textContentM908clone = textContent.m908clone();
                        textContentM908clone.setText(string);
                        message.setContent(FormatExtensionKtKt.toJSONString(textContentM908clone));
                    }
                }
            }
        }
    }

    public static Pair LIZ(C1727100uw5 c1727100uw5, Message message, Long l, String str) {
        boolean z;
        String str2;
        int iIntValue;
        Object contentObj = message.getContentObj();
        if (contentObj != null) {
            if (!(contentObj instanceof TextContent)) {
                contentObj = null;
            }
            TextContent textContent = (TextContent) contentObj;
            if (textContent != null && textContent.getText() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(str);
                sb.append(' ');
                String strRelease = StringBuilderCache.release(sb);
                String text = textContent.getText();
                StringBuilder sb2 = new StringBuilder(text);
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
                if (richTextInfos != null) {
                    Iterator<RichTextInfo> it = richTextInfos.iterator();
                    boolean z2 = false;
                    int length = 0;
                    while (it.hasNext()) {
                        RichTextInfo next = it.next();
                        RichTextInfo richTextInfoCopy = next.copy(next.info, next.infoType, next.location, next.length);
                        arrayList.add(richTextInfoCopy);
                        if (linkedHashMap.containsKey(Integer.valueOf(next.getLocation()))) {
                            int location = richTextInfoCopy.getLocation();
                            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(next.getLocation()));
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            richTextInfoCopy.setLocation(location + iIntValue);
                            z = false;
                        } else {
                            richTextInfoCopy.setLocation(richTextInfoCopy.getLocation() + length);
                            linkedHashMap.put(Integer.valueOf(next.getLocation()), Integer.valueOf(length));
                            z = true;
                        }
                        HashMap<String, String> info = next.getInfo();
                        if (info != null && (str2 = info.get("uid")) != null && str2.length() != 0 && text.charAt(next.getLocation()) == '@') {
                            if (l != null && Intrinsics.areEqual(str2, l.toString())) {
                                if (z) {
                                    sb2.replace(richTextInfoCopy.getLocation(), richTextInfoCopy.getLocation() + richTextInfoCopy.getLength(), strRelease);
                                    length += strRelease.length() - next.getLength();
                                    linkedHashMap2.put(Integer.valueOf(next.getLocation()), Integer.valueOf(next.getLength()));
                                }
                                richTextInfoCopy.setLength(strRelease.length());
                                z2 = true;
                            } else if (!Intrinsics.areEqual(str2, C0FQE.LIZ())) {
                                int location2 = richTextInfoCopy.getLocation() + richTextInfoCopy.getLength();
                                for (int location3 = richTextInfoCopy.getLocation() + 1; location3 < location2; location3++) {
                                    if (!CharsKt__CharJVMKt.isWhitespace(sb2.charAt(location3))) {
                                        sb2.setCharAt(location3, 'x');
                                        z2 = true;
                                    }
                                }
                            }
                        } else if (linkedHashMap2.containsKey(Integer.valueOf(next.getLocation())) && next.getInfoType() == 2) {
                            richTextInfoCopy.setLength(strRelease.length());
                        }
                    }
                    if (z2) {
                        String string = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return TuplesKt.to(string, arrayList);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
