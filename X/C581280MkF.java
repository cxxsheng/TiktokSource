package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0MkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581280MkF {
    public static final /* synthetic */ int LIZ = 0;

    public static C581260MkD LIZ(Message message) {
        Object next;
        Intrinsics.checkNotNullParameter(message, "message");
        int iIntValue = 0;
        if (IMMsgPunishFoldSetting.LIZ()) {
            String str = message.getExt().get("a:s_below_msg_tips");
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                str = null;
            }
            String str3 = str;
            if ((str3 != null || (str3 = message.getExt().get("a:s_below_msg_tips_new")) != null) && !StringsKt__StringsKt.isBlank(str3)) {
                try {
                    List list = (List) GsonUtil.LJFF(str3, new TypeToken<List<? extends C581310MkI>>() { // from class: X.08BX
                    }.getType());
                    if (list != null) {
                        InterfaceC577330Mds.LIZ.getClass();
                        C577320Mdr.LIZ();
                        long uid = SDKManager.o.getUid();
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C581310MkI c581310MkI = (C581310MkI) next;
                                String strLIZJ = c581310MkI.LIZJ();
                                if (strLIZJ != null && strLIZJ.length() != 0) {
                                    List<Long> listLIZLLL = c581310MkI.LIZLLL();
                                    if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                                        List<Long> listLIZLLL2 = c581310MkI.LIZLLL();
                                        if (listLIZLLL2 != null && listLIZLLL2.contains(Long.valueOf(uid))) {
                                            break;
                                        }
                                    } else {
                                        List<Long> listLIZIZ = c581310MkI.LIZIZ();
                                        if (listLIZIZ == null || !listLIZIZ.contains(Long.valueOf(uid))) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C581310MkI c581310MkI2 = (C581310MkI) next;
                        if (c581310MkI2 == null) {
                            return null;
                        }
                        String strLIZJ2 = c581310MkI2.LIZJ();
                        Integer numLIZ = c581310MkI2.LIZ();
                        if (numLIZ != null) {
                            iIntValue = numLIZ.intValue();
                        }
                        return new C581260MkD(iIntValue, strLIZJ2);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.ut.celltips.CellTipsHelper", "gbelmstipi", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 14);
                }
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    public static final C581230MkA LIZIZ(C581320MkJ c581320MkJ) {
        boolean z;
        SystemContent.Key[] keyArrLIZLLL;
        String strLJ;
        SystemContent.Key[] keyArrLIZIZ;
        if (c581320MkJ == null) {
            return null;
        }
        String strLIZJ = c581320MkJ.LIZJ();
        if (strLIZJ != null && strLIZJ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (keyArrLIZIZ = c581320MkJ.LIZIZ()) != null && keyArrLIZIZ.length != 0) {
            keyArrLIZLLL = c581320MkJ.LIZIZ();
            strLJ = c581320MkJ.LIZJ();
            Intrinsics.checkNotNull(strLJ);
        } else {
            keyArrLIZLLL = c581320MkJ.LIZLLL();
            strLJ = c581320MkJ.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
        }
        if (strLJ.length() == 0) {
            return null;
        }
        if (keyArrLIZLLL != null && keyArrLIZLLL.length != 0) {
            int length = keyArrLIZLLL.length;
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = 0;
            }
            int length2 = keyArrLIZLLL.length;
            for (int i2 = 0; i2 < length2; i2++) {
                SystemContent.Key key = keyArrLIZLLL[i2];
                if (key != null && !TextUtils.isEmpty(key.getKey()) && !TextUtils.isEmpty(key.getName())) {
                    if (!MessageViewHelper.LJIIIZ(key.getAction())) {
                        if (TextUtils.isEmpty(c581320MkJ.LIZ())) {
                            return null;
                        }
                        return new C581230MkA(c581320MkJ.LIZ(), 0, (SystemContent.Key[]) null, (int[]) null, 30);
                    }
                    String str = String.format("{{%s}}", Arrays.copyOf(new Object[]{key.getKey()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJ, str, 0, false, 6, (Object) null);
                    iArr[i2] = iIndexOf$default;
                    if (iIndexOf$default >= 0) {
                        String name = key.getName();
                        if (name == null) {
                            name = "";
                        }
                        strLJ = StringsKt__StringsJVMKt.replace$default(strLJ, str, name, false, 4, (Object) null);
                    }
                }
            }
            return new C581230MkA(strLJ, 1, keyArrLIZLLL, iArr, 16);
        }
        return new C581230MkA(strLJ, 0, (SystemContent.Key[]) null, (int[]) null, 30);
    }

    public static void LIZJ(Context context, C581260MkD tipsInfo) {
        ImageSpan imageSpan;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tipsInfo, "tipsInfo");
        CharSequence charSequence = tipsInfo.LIZ;
        if (charSequence != null && charSequence.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('_');
            sb.append((Object) tipsInfo.LIZ);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_below_tips_warning_icon);
            if (drawable != null) {
                Drawable drawableMutate = drawable.mutate();
                DrawableCompat.wrap(drawableMutate);
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(...)");
                drawableMutate.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
                if (Build.VERSION.SDK_INT >= 29) {
                    imageSpan = new ImageSpan(drawableMutate, 2);
                } else {
                    imageSpan = new ImageSpan(drawableMutate, 1);
                }
            } else if (Build.VERSION.SDK_INT >= 29) {
                imageSpan = new ImageSpan(context, R.drawable.im_below_tips_warning_icon, 2);
            } else {
                imageSpan = new ImageSpan(context, R.drawable.im_below_tips_warning_icon, 1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, 0, 1, 33);
            tipsInfo.LIZ = spannableString;
        }
    }

    @JvmStatic
    public static final void LIZLLL(Context context, C581230MkA c581230MkA, Message msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c581230MkA.LIZJ != null && c581230MkA.LIZLLL != null) {
            SpannableString spannableString = new SpannableString(c581230MkA.LIZ);
            c581230MkA.LIZ = spannableString;
            SystemContent.Key[] keyArr = c581230MkA.LIZJ;
            int[] iArr = c581230MkA.LIZLLL;
            if (keyArr != null && iArr != null) {
                int length = keyArr.length;
                for (int i = 0; i < length; i++) {
                    SystemContent.Key key = keyArr[i];
                    if (key != null && !TextUtils.isEmpty(key.getKey()) && !TextUtils.isEmpty(key.getName()) && iArr[i] >= 0) {
                        int iLJII = MessageViewHelper.LJII(msg, context);
                        String strValueOf = String.valueOf(msg.getSender());
                        String secSender = msg.getSecSender();
                        secSender.toString();
                        C0MRP c0mrpLIZ = C581290MkG.LIZ(iLJII, strValueOf, secSender, Long.valueOf(msg.getMsgId()), Long.valueOf(msg.getConversationShortId()), key, null);
                        int i2 = iArr[i];
                        String name = key.getName();
                        if (name == null) {
                            name = "";
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c0mrpLIZ, i2, name.length() + i2, 33);
                    }
                }
            }
        }
    }
}
