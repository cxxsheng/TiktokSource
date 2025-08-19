package X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IRichTextFontStyle;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717520ugd {
    public static final /* synthetic */ int LIZ = 0;

    public static ArrayList LIZ(String str, List list) {
        boolean z;
        String str2;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1717130ug0 c1717130ug0 = (C1717130ug0) it.next();
                String strLIZIZ = c1717130ug0.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || (c1717130ug0.LJ() != 0 && c1717130ug0.LJ() != 2)) {
                    String strLIZLLL = c1717130ug0.LIZLLL();
                    if ((strLIZLLL != null && strLIZLLL.length() != 0) || c1717130ug0.LJ() != 1) {
                        if (c1717130ug0.LIZJ() != null) {
                            if (c1717130ug0.LJ() == 0) {
                                Pair[] pairArr = new Pair[2];
                                String strLIZIZ2 = c1717130ug0.LIZIZ();
                                Intrinsics.checkNotNull(strLIZIZ2);
                                pairArr[0] = TuplesKt.to("uid", strLIZIZ2);
                                if (str == null) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                pairArr[1] = TuplesKt.to("con_id", str2);
                                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                                Range rangeLIZJ = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ);
                                int from = rangeLIZJ.getFrom();
                                Range rangeLIZJ2 = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ2);
                                int to = rangeLIZJ2.getTo();
                                Range rangeLIZJ3 = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ3);
                                arrayList.add(new RichTextInfo(mapHashMapOf, 1, from, to - rangeLIZJ3.getFrom()));
                            } else if (c1717130ug0.LJ() == 2) {
                                String strLIZIZ3 = c1717130ug0.LIZIZ();
                                Intrinsics.checkNotNull(strLIZIZ3);
                                HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("mention_label", strLIZIZ3));
                                Range rangeLIZJ4 = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ4);
                                int from2 = rangeLIZJ4.getFrom();
                                Range rangeLIZJ5 = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ5);
                                int to2 = rangeLIZJ5.getTo();
                                Range rangeLIZJ6 = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ6);
                                arrayList.add(new RichTextInfo(mapHashMapOf2, 4, from2, to2 - rangeLIZJ6.getFrom()));
                            }
                            HashMap mapHashMapOf3 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("font_weight", "2"));
                            Range rangeLIZJ7 = c1717130ug0.LIZJ();
                            Intrinsics.checkNotNull(rangeLIZJ7);
                            int from3 = rangeLIZJ7.getFrom();
                            Range rangeLIZJ8 = c1717130ug0.LIZJ();
                            Intrinsics.checkNotNull(rangeLIZJ8);
                            int to3 = rangeLIZJ8.getTo();
                            Range rangeLIZJ9 = c1717130ug0.LIZJ();
                            Intrinsics.checkNotNull(rangeLIZJ9);
                            arrayList.add(new RichTextInfo(mapHashMapOf3, 2, from3, to3 - rangeLIZJ9.getFrom()));
                            if (c1717130ug0.LJI()) {
                                HashMap mapHashMapOf4 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("image_name", "ai_tag"));
                                Range rangeLIZJ10 = c1717130ug0.LIZJ();
                                Intrinsics.checkNotNull(rangeLIZJ10);
                                arrayList.add(new RichTextInfo(mapHashMapOf4, 8, rangeLIZJ10.getTo() - 1, 1));
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public static SpannableString LIZIZ(Context context, int i, String str, ArrayList arrayList) {
        if (str != null && str.length() != 0) {
            SpannableString spannableString = new SpannableString(str);
            LIZJ(context, i, spannableString, arrayList);
            return spannableString;
        }
        return new SpannableString("");
    }

    public static void LIZJ(Context context, final int i, SpannableString spannableString, ArrayList arrayList) {
        String str;
        Object next;
        boolean zAreEqual;
        Context contextLIZJ;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next2 = it.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                RichTextInfo richTextInfo = (RichTextInfo) next2;
                if (richTextInfo != null) {
                    int location = richTextInfo.getLocation();
                    int location2 = (richTextInfo.getLocation() + richTextInfo.getLength()) - 1;
                    int infoType = richTextInfo.getInfoType();
                    if (infoType != 1) {
                        if (infoType != 2) {
                            String str2 = null;
                            if (infoType != 4) {
                                if (infoType != 8) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("IRichTextType =");
                                    sb.append(richTextInfo.getInfoType());
                                    sb.append(" not support");
                                    IMLog.i("RichTextHelper", StringBuilderCache.release(sb));
                                } else {
                                    HashMap<String, String> info = richTextInfo.getInfo();
                                    if (info != null) {
                                        str = info.get("image_name");
                                    } else {
                                        str = null;
                                    }
                                    if ((IMGroupAIDoubleFuncSetting.LIZ() & 32) == 32 && Intrinsics.areEqual(str, "ai_tag")) {
                                        try {
                                            Iterator it2 = arrayList.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                    if (((RichTextInfo) next).getInfoType() == 2) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            RichTextInfo richTextInfo2 = (RichTextInfo) next;
                                            if (richTextInfo2 != null) {
                                                HashMap<String, String> info2 = richTextInfo2.getInfo();
                                                if (info2 != null) {
                                                    str2 = info2.get("font_weight");
                                                }
                                                zAreEqual = Intrinsics.areEqual(str2, "2");
                                            } else {
                                                zAreEqual = false;
                                            }
                                            if (context != null) {
                                                contextLIZJ = context;
                                            } else {
                                                contextLIZJ = C1740710vI2.LIZJ();
                                            }
                                            Intrinsics.checkNotNull(contextLIZJ);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, C1747050vSG.LIZ(contextLIZJ, i, 12, true, zAreEqual), richTextInfo.getLocation(), richTextInfo.getLocation() + richTextInfo.getLength(), 33);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.ric", "serictei", "java/lang/Throwable", ProfileManager.VERSION);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("TYPE_AI_DOUBLE e=");
                                            String message = th.getMessage();
                                            Intrinsics.checkNotNull(message);
                                            sb2.append(message);
                                            IMLog.i("RichTextHelper", StringBuilderCache.release(sb2));
                                        }
                                    }
                                }
                            } else {
                                HashMap<String, String> info3 = richTextInfo.getInfo();
                                if (info3 != null) {
                                    str2 = info3.get("mention_label");
                                }
                                if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                                    try {
                                        final int infoType2 = richTextInfo.getInfoType();
                                        final HashMap<String, String> info4 = richTextInfo.getInfo();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(infoType2, i, info4) { // from class: X.0Lu1
                                            public final int a;
                                            public final HashMap<String, String> b;
                                            public final int c;

                                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                            public final void updateDrawState(TextPaint ds) {
                                                Intrinsics.checkNotNullParameter(ds, "ds");
                                                ds.setColor(this.c);
                                            }

                                            @Override // android.text.style.ClickableSpan
                                            public final void onClick(View widget) {
                                                HashMap<String, String> map;
                                                Intrinsics.checkNotNullParameter(widget, "widget");
                                                if (!C1373505Ja.LIZIZ(widget, 1200) && this.a == 1 && (map = this.b) != null) {
                                                    String str3 = map.get("uid");
                                                    String str4 = map.get("con_id");
                                                    if (str3 != null) {
                                                        if (str4 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putString("im_share_merge_scene", map.get("im_share_merge_scene"));
                                                            C1748700vUv.LIZ.LJII(str3, str4, null, false, "click_at", bundle, "chat");
                                                        } else {
                                                            C1748700vUv.LJ(C1748700vUv.LIZ, str3);
                                                        }
                                                    }
                                                    String str5 = map.get("need_mob_error");
                                                    if (!(str5 instanceof Boolean)) {
                                                        str5 = null;
                                                    }
                                                    if (Intrinsics.areEqual(str5, Boolean.TRUE)) {
                                                        new C1854550yFe();
                                                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                                        c1849320y7D.LJJIFFI("enter_method", "click_error_card");
                                                        c1849320y7D.LJJIFFI("enter_from", "chat");
                                                        C1866710yZG.LJFF("enter_personal_detail", c1849320y7D.builder());
                                                    }
                                                }
                                            }

                                            {
                                                this.a = infoType2;
                                                this.b = info4;
                                                this.c = i;
                                            }
                                        }, location, location2, 18);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.cha.ric", "serictei", "java/lang/Throwable", ProfileManager.VERSION);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("TYPE_COLLECTION_MENTION e=");
                                        String message2 = th2.getMessage();
                                        Intrinsics.checkNotNull(message2);
                                        sb3.append(message2);
                                        IMLog.i("RichTextHelper", StringBuilderCache.release(sb3));
                                    }
                                }
                            }
                        } else {
                            HashMap<String, String> info5 = richTextInfo.getInfo();
                            if (info5 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(IRichTextFontStyle.INSTANCE.getSystemStyle((int) Double.parseDouble(String.valueOf(info5.get("font_weight"))))), location, location2, 18);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.i.sd.cha.ric", "serictei", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("TYPE_TEXT_STYLE e=");
                                    String message3 = th3.getMessage();
                                    Intrinsics.checkNotNull(message3);
                                    sb4.append(message3);
                                    IMLog.i("RichTextHelper", StringBuilderCache.release(sb4));
                                }
                            }
                        }
                    } else {
                        try {
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableString.getSpans(location, location2, ClickableSpan.class);
                            if (clickableSpanArr != null) {
                                for (ClickableSpan clickableSpan : clickableSpanArr) {
                                    spannableString.removeSpan(clickableSpan);
                                }
                            }
                            final int infoType3 = richTextInfo.getInfoType();
                            final HashMap<String, String> info6 = richTextInfo.getInfo();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(infoType3, i, info6) { // from class: X.0Lu1
                                public final int a;
                                public final HashMap<String, String> b;
                                public final int c;

                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    ds.setColor(this.c);
                                }

                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    HashMap<String, String> map;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    if (!C1373505Ja.LIZIZ(widget, 1200) && this.a == 1 && (map = this.b) != null) {
                                        String str3 = map.get("uid");
                                        String str4 = map.get("con_id");
                                        if (str3 != null) {
                                            if (str4 != null) {
                                                Bundle bundle = new Bundle();
                                                bundle.putString("im_share_merge_scene", map.get("im_share_merge_scene"));
                                                C1748700vUv.LIZ.LJII(str3, str4, null, false, "click_at", bundle, "chat");
                                            } else {
                                                C1748700vUv.LJ(C1748700vUv.LIZ, str3);
                                            }
                                        }
                                        String str5 = map.get("need_mob_error");
                                        if (!(str5 instanceof Boolean)) {
                                            str5 = null;
                                        }
                                        if (Intrinsics.areEqual(str5, Boolean.TRUE)) {
                                            new C1854550yFe();
                                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                            c1849320y7D.LJJIFFI("enter_method", "click_error_card");
                                            c1849320y7D.LJJIFFI("enter_from", "chat");
                                            C1866710yZG.LJFF("enter_personal_detail", c1849320y7D.builder());
                                        }
                                    }
                                }

                                {
                                    this.a = infoType3;
                                    this.b = info6;
                                    this.c = i;
                                }
                            }, location, location2, 18);
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.i.sd.cha.ric", "serictei", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("TYPE_JUMP_USER_PROFILE e=");
                            String message4 = th4.getMessage();
                            Intrinsics.checkNotNull(message4);
                            sb5.append(message4);
                            IMLog.i("RichTextHelper", StringBuilderCache.release(sb5));
                        }
                    }
                }
            }
        }
    }
}
