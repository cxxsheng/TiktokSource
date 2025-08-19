package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TJP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TJP {
    public static final Pattern LIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(.|\\r\\n|\\r|\\n)*[\\[_`~!@#$%^&*()+=|{}':;\",\\\\\\].<>《》/?？～！￥…（）\\-—–【】‘；：”“’。，、•⋯·°]$");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    public static boolean LIZJ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model.isImageEditMode();
    }

    public static boolean LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!CreationReviewerExtKt.LLLLLLZ(creationData) && !CreationReviewerExtKt.j(creationData) && !CreationReviewerExtKt.k0(creationData)) {
            return false;
        }
        return true;
    }

    public static Pair LJFF(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.isImageEditMode()) {
            return new Pair(null, null);
        }
        return LIZ(model);
    }

    public static void LJII(CreationData creationData) {
        List<TextExtraStruct> textExtra;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!LIZLLL(creationData)) {
            return;
        }
        ALog.d("IndependentCaption", "<recalCaptionAndExtra>");
        Pair pairLJI = LJI(creationData);
        creationData.getPublishModel().setTitle(null);
        PublishModel publishModel = creationData.getPublishModel();
        String text = (String) pairLJI.getFirst();
        if (text == null) {
            text = creationData.getPublishModel().getText();
        }
        publishModel.setText(text);
        PublishModel publishModel2 = creationData.getPublishModel();
        List list = (List) pairLJI.getSecond();
        if (list == null || (textExtra = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            textExtra = creationData.getPublishModel().getTextExtra();
        }
        publishModel2.setTextExtra(textExtra);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<recalCaptionAndExtra>    text = <");
        sb.append(creationData.getPublishModel().getText());
        sb.append('>');
        ALog.d("IndependentCaption", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8) {
        /*
            java.lang.String r6 = ""
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()
            java.lang.String r5 = r0.getTitle()
            r7 = 1
            if (r5 == 0) goto La2
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto La2
            char[] r1 = r5.toCharArray()
            java.lang.String r0 = "toCharArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length
            int r0 = r0 - r7
            char r2 = r1[r0]
            java.util.regex.Pattern r1 = X.C0TJP.LIZ     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L5a
            java.util.regex.Matcher r0 = r1.matcher(r0)     // Catch: java.lang.Exception -> L5a
            boolean r1 = r0.find()     // Catch: java.lang.Exception -> L5a
            r0 = 97
            if (r0 > r2) goto L37
            r0 = 123(0x7b, float:1.72E-43)
            if (r2 >= r0) goto L43
            goto L3f
        L37:
            r0 = 65
            if (r0 > r2) goto L43
            r0 = 91
            if (r2 >= r0) goto L43
        L3f:
            r7 = 0
        L40:
            if (r1 != 0) goto L58
            goto L45
        L43:
            r7 = 1
            goto L40
        L45:
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()     // Catch: java.lang.Exception -> L56
            java.lang.String r0 = r0.getText()     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L58
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Exception -> L56
            if (r0 != 0) goto L58
            goto L73
        L56:
            r4 = move-exception
            goto L5b
        L58:
            r3 = r6
            goto L77
        L5a:
            r4 = move-exception
        L5b:
            java.lang.String r3 = "c.s.a.u.aw.sho.uti.ind3"
            java.lang.String r2 = "cal3cap1andex"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "creation_jdk_17_marcher"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
            if (r7 == 0) goto L70
            goto L75
        L70:
            java.lang.String r3 = "."
            goto L77
        L73:
            if (r7 == 0) goto L70
        L75:
            java.lang.String r3 = "。"
        L77:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r3)
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()
            java.lang.String r0 = r0.getText()
            if (r0 == 0) goto L8d
            r6 = r0
        L8d:
            r1.append(r6)
            java.lang.String r2 = r1.toString()
            kotlin.Pair r1 = new kotlin.Pair
            java.util.List r0 = r8.getStructList()
            java.util.List r0 = LIZIZ(r5, r3, r0)
            r1.<init>(r2, r0)
            return r1
        La2:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "<calCaptionAndExtra>   caption is null or blank = <"
            r1.append(r0)
            r1.append(r5)
            r0 = 62
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IndependentCaption"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            kotlin.Pair r1 = new kotlin.Pair
            r0 = 0
            r1.<init>(r0, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TJP.LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = LIZLLL(r8)
            r2 = 0
            if (r0 != 0) goto L12
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r2)
            return r0
        L12:
            java.lang.String r6 = ""
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()
            java.lang.String r5 = r0.getTitle()
            r7 = 1
            if (r5 == 0) goto Lb8
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto Lb8
            char[] r1 = r5.toCharArray()
            java.lang.String r0 = "toCharArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length
            int r0 = r0 - r7
            char r2 = r1[r0]
            java.util.regex.Pattern r1 = X.C0TJP.LIZ     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L6c
            java.util.regex.Matcher r0 = r1.matcher(r0)     // Catch: java.lang.Exception -> L6c
            boolean r1 = r0.find()     // Catch: java.lang.Exception -> L6c
            r0 = 97
            if (r0 > r2) goto L49
            r0 = 123(0x7b, float:1.72E-43)
            if (r2 >= r0) goto L55
            goto L51
        L49:
            r0 = 65
            if (r0 > r2) goto L55
            r0 = 91
            if (r2 >= r0) goto L55
        L51:
            r7 = 0
        L52:
            if (r1 != 0) goto L6a
            goto L57
        L55:
            r7 = 1
            goto L52
        L57:
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()     // Catch: java.lang.Exception -> L68
            java.lang.String r0 = r0.getText()     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L6a
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Exception -> L68
            if (r0 != 0) goto L6a
            goto L85
        L68:
            r4 = move-exception
            goto L6d
        L6a:
            r2 = r6
            goto L89
        L6c:
            r4 = move-exception
        L6d:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.uti.ind3"
            java.lang.String r0 = "cal3cap1andex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "creation_jdk_17_marcher"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
            if (r7 == 0) goto L82
            goto L87
        L82:
            java.lang.String r2 = "."
            goto L89
        L85:
            if (r7 == 0) goto L82
        L87:
            java.lang.String r2 = "。"
        L89:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r2)
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()
            java.lang.String r0 = r0.getText()
            if (r0 == 0) goto L9f
            r6 = r0
        L9f:
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            kotlin.Pair r3 = new kotlin.Pair
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()
            java.util.List r0 = r0.getTextExtra()
            java.util.List r0 = LIZIZ(r5, r2, r0)
            r3.<init>(r1, r0)
            return r3
        Lb8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "<calCaptionAndExtra>   caption is null or blank = <"
            r1.append(r0)
            r1.append(r5)
            r0 = 62
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IndependentCaption"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TJP.LJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):kotlin.Pair");
    }

    public static void LJIIIIZZ(VideoPublishEditModel model) {
        Iterator<TextExtraStruct> it;
        String strSubstring;
        String strSubstring2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.isImageEditMode()) {
            return;
        }
        ALog.d("IndependentCaption", "<restoreCaptionAndExtra>");
        List<TextExtraStruct> structList = model.getStructList();
        if (structList != null && (it = structList.iterator()) != null) {
            int end = 0;
            int end2 = 0;
            while (it.hasNext()) {
                TextExtraStruct next = it.next();
                if (next.getType() == 7) {
                    end = next.getEnd() - next.getStart();
                    it.remove();
                } else if (next.getType() == 8) {
                    end2 = next.getEnd() - next.getStart();
                    it.remove();
                }
            }
            List<TextExtraStruct> structList2 = model.getStructList();
            if (structList2 != null) {
                for (TextExtraStruct textExtraStruct : structList2) {
                    int i = end + end2;
                    textExtraStruct.setStart(textExtraStruct.getStart() - i);
                    textExtraStruct.setEnd(textExtraStruct.getEnd() - i);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<restoreCaptionAndExtra>   original-text = ");
            sb.append(model.getPublishModel().getText());
            sb.append(", captionOffset = <");
            sb.append(end);
            sb.append(">, splitOffset = <");
            sb.append(end2);
            sb.append('>');
            ALog.d("IndependentCaption", StringBuilderCache.release(sb));
            String text = model.getPublishModel().getText();
            if (text != null && !StringsKt__StringsKt.isBlank(text)) {
                PublishModel publishModel = model.getPublishModel();
                String text2 = model.getPublishModel().getText();
                String str = null;
                if (text2 != null) {
                    strSubstring = text2.substring(0, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = null;
                }
                publishModel.setTitle(strSubstring);
                String text3 = model.getPublishModel().getText();
                if (text3 != null) {
                    strSubstring2 = text3.substring(end + end2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                } else {
                    strSubstring2 = null;
                }
                PublishModel publishModel2 = model.getPublishModel();
                if (strSubstring2 != null && !StringsKt__StringsKt.isBlank(strSubstring2)) {
                    str = strSubstring2;
                }
                publishModel2.setText(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("<restoreCaptionAndExtra>   title = <");
                sb2.append(model.getPublishModel().getTitle());
                sb2.append(">, text = <");
                sb2.append(model.getPublishModel().getText());
                sb2.append('>');
                ALog.d("IndependentCaption", StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r6 = ""
            r3 = 1
            if (r7 == 0) goto L37
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L37
            r0 = 0
        Lc:
            if (r0 != 0) goto L81
            char[] r1 = r7.toCharArray()
            java.lang.String r0 = "toCharArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length
            int r0 = r0 - r3
            char r2 = r1[r0]
            r0 = 97
            if (r0 > r2) goto L35
            r0 = 123(0x7b, float:1.72E-43)
            if (r2 >= r0) goto L35
            r0 = 1
        L24:
            if (r0 != 0) goto L39
            r0 = 65
            if (r0 > r2) goto L33
            r0 = 91
            if (r2 >= r0) goto L33
            r0 = 1
        L2f:
            if (r0 != 0) goto L39
            r5 = 1
            goto L3a
        L33:
            r0 = 0
            goto L2f
        L35:
            r0 = 0
            goto L24
        L37:
            r0 = 1
            goto Lc
        L39:
            r5 = 0
        L3a:
            java.util.regex.Pattern r1 = X.C0TJP.LIZ     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L5a
            java.util.regex.Matcher r0 = r1.matcher(r0)     // Catch: java.lang.Exception -> L5a
            boolean r0 = r0.find()     // Catch: java.lang.Exception -> L5a
            if (r0 != 0) goto L58
            if (r8 == 0) goto L53
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)     // Catch: java.lang.Exception -> L5a
            if (r0 != 0) goto L53
            r3 = 0
        L53:
            if (r3 != 0) goto L58
            if (r5 == 0) goto L7e
            goto L6f
        L58:
            r1 = r6
            goto L71
        L5a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.uti.ind3"
            java.lang.String r2 = "mixcap1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "creation_jdk_17_marcher"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
            if (r5 == 0) goto L7e
        L6f:
            java.lang.String r1 = "。"
        L71:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r8 != 0) goto L79
            r8 = r6
        L79:
            java.lang.String r0 = O.O.C(r7, r1, r8)
            return r0
        L7e:
            java.lang.String r1 = "."
            goto L71
        L81:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TJP.LJ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static List LIZIZ(String str, String str2, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                TextExtraStruct textExtraStructM943clone = textExtraStruct.m943clone();
                Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                textExtraStructM943clone.setStart(textExtraStruct.getStart() + str.length() + str2.length());
                textExtraStructM943clone.setEnd(textExtraStruct.getEnd() + str.length() + str2.length());
                arrayList.add(textExtraStructM943clone);
            }
        }
        int length = str.length();
        TextExtraStruct textExtraStruct2 = new TextExtraStruct();
        textExtraStruct2.setStart(0);
        textExtraStruct2.setEnd(length);
        textExtraStruct2.setType(7);
        arrayList.add(textExtraStruct2);
        if ((!StringsKt__StringsKt.isBlank(str2)) && str2 != null) {
            int length2 = str.length();
            int length3 = str.length() + 1;
            TextExtraStruct textExtraStruct3 = new TextExtraStruct();
            textExtraStruct3.setStart(length2);
            textExtraStruct3.setEnd(length3);
            textExtraStruct3.setType(8);
            arrayList.add(textExtraStruct3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<fillCaptionExtra>   caption = <");
        sb.append(str);
        sb.append(">, splitSymbol = <");
        sb.append(str2);
        sb.append('>');
        ALog.d("IndependentCaption", StringBuilderCache.release(sb));
        return arrayList;
    }
}
