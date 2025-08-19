package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.CutSameConsumer;
import com.bytedance.ies.nle.editor_jni.CutSameJNI;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEFTemplateDynamicSlotCutter;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762520Tot {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:109:0x029e A[Catch: all -> 0x03be, LOOP:7: B:107:0x0298->B:109:0x029e, LOOP_END, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02be A[Catch: all -> 0x03be, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02dd A[Catch: all -> 0x03be, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x031e A[Catch: all -> 0x03be, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0379 A[Catch: all -> 0x03be, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0393 A[Catch: all -> 0x03be, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039e A[Catch: all -> 0x03be, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e A[Catch: all -> 0x03be, TRY_ENTER, TryCatch #0 {all -> 0x03be, blocks: (B:5:0x000c, B:7:0x0013, B:9:0x0019, B:10:0x0029, B:12:0x0037, B:13:0x003b, B:15:0x0050, B:16:0x0058, B:23:0x0070, B:25:0x0076, B:27:0x007c, B:38:0x0099, B:41:0x00a4, B:43:0x00aa, B:45:0x00b0, B:54:0x00ca, B:55:0x0110, B:58:0x011e, B:59:0x0138, B:61:0x013e, B:62:0x014f, B:63:0x0158, B:65:0x015e, B:67:0x016f, B:68:0x0173, B:69:0x0177, B:71:0x017d, B:73:0x0191, B:74:0x0195, B:76:0x019d, B:78:0x01a1, B:79:0x01ad, B:81:0x01b5, B:83:0x01be, B:84:0x01d2, B:86:0x01d8, B:87:0x01e9, B:88:0x01f2, B:90:0x01f8, B:92:0x0209, B:93:0x020d, B:94:0x0211, B:96:0x0217, B:98:0x0223, B:100:0x022d, B:102:0x0233, B:104:0x023d, B:105:0x0249, B:106:0x0284, B:107:0x0298, B:109:0x029e, B:110:0x02af, B:111:0x02b8, B:113:0x02be, B:115:0x02cf, B:116:0x02d3, B:117:0x02d7, B:119:0x02dd, B:121:0x02f4, B:123:0x02fa, B:125:0x0302, B:126:0x0306, B:128:0x031e, B:129:0x0320, B:130:0x0373, B:132:0x0379, B:134:0x038f, B:136:0x0396, B:138:0x039e, B:139:0x03ac, B:135:0x0393, B:49:0x00ba, B:51:0x00c0, B:53:0x00c6, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:20:0x0063), top: B:146:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r20, com.bytedance.ies.nle.editor_jni.NLEEditor r21) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C762520Tot.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.bytedance.ies.nle.editor_jni.NLEEditor):void");
    }

    public static void LIZ(final NLEEditor nLEEditor, final MvThemeCreationData mvThemeCreationData, boolean z, final CutSource cutSource, String str, final ArrayList arrayList, final ArrayList arrayList2) {
        if (z) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            C1G59.LJIILJJIL(infiniFramework, "restore", "prepareByNLETemplateSource start");
            final Context contextLIZIZ = C765500Tth.LIZIZ();
            NLETemplateSource nLETemplateSource = new NLETemplateSource(contextLIZIZ, cutSource, str, 8);
            nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(contextLIZIZ, null)));
            nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(contextLIZIZ));
            nLETemplateSource.LIZ(new C762270ToU() { // from class: X.0eYY
                @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onSuccess(NLETemplateModel nLETemplateModel) {
                    if (nLETemplateModel == null) {
                        return;
                    }
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nLETemplateModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (it.hasNext()) {
                        NLETrack next = it.next();
                        Intrinsics.checkNotNull(next);
                        C712030Rpe.LJJI(next);
                    }
                    nLEEditor.LJIILLIIL(nLETemplateModel);
                    C1G59.LJIILJJIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "restore", "prepare success");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
                @Override // X.C762270ToU, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onPreSuccess(NLETemplateModel nLETemplateModel) throws NoSuchAlgorithmException {
                    ArrayList arrayListEmptyList;
                    ArrayList arrayList3;
                    ArrayList<NLETrackSlot> arrayListLJLIIIL;
                    Object next;
                    if (nLETemplateModel != null) {
                        C1095240eUx.LIZJ(nLETemplateModel, contextLIZIZ, arrayList);
                        C1095240eUx.LIZLLL(nLETemplateModel, arrayList2);
                    }
                    CutSameEditData mvCutSameData = mvThemeCreationData.getMvCutSameData();
                    if (mvCutSameData != null && mvCutSameData.isDynamicSlot()) {
                        ArrayList<MediaItem> arrayList4 = arrayList;
                        if (nLETemplateModel == null) {
                            arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList<NLETrackSlot> arrayListLJLIIIL2 = nLETemplateModel.LJLIIIL();
                            Intrinsics.checkNotNull(arrayListLJLIIIL2);
                            Iterator<NLETrackSlot> it = arrayListLJLIIIL2.iterator();
                            while (it.hasNext()) {
                                NLETrackSlot next2 = it.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                                String strLJIILL = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL);
                                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                                    Iterator<MediaItem> it2 = arrayList4.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            MediaItem next3 = it2.next();
                                            if (next3.l.length() > 0 && Intrinsics.areEqual(next3.a, strLJIILL)) {
                                                String uuid = next2.getUUID();
                                                uuid.toString();
                                                arrayList5.add(uuid);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getFilliingSlotIDs[] ");
                            sb.append(arrayList5);
                            C1G59.LJIILJJIL(infiniFramework2, "restore", StringBuilderCache.release(sb));
                            arrayListEmptyList = arrayList5;
                        }
                        ArrayList arrayList6 = new ArrayList(arrayListEmptyList);
                        String str2 = cutSource.a;
                        int size = arrayListEmptyList.size();
                        String strLIZ = TemplateFilesManager.LIZ(str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(TemplateFilesManager.LIZIZ(C765500Tth.LIZIZ(), TemplateFilesManager.Directory.TEMPLATE_CACHE));
                        sb2.append('/');
                        sb2.append(strLIZ);
                        sb2.append("/Flexslots.json");
                        String strRelease = StringBuilderCache.release(sb2);
                        FileUtils fileUtils = FileUtils.LIZ;
                        Context contextLIZIZ2 = C765500Tth.LIZIZ();
                        fileUtils.getClass();
                        if (FileUtils.LJFF(contextLIZIZ2, strRelease)) {
                            arrayList3 = NLETemplateJNI.NLEFTemplateDynamicSlotCutter_fetchRecommendSlotDuratioinsFromLab(FileUtils.LJIIIIZZ(strRelease), size);
                            Intrinsics.checkNotNullExpressionValue(arrayList3, "fetchRecommendSlotDuratioinsFromLab(...)");
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        NLEFTemplateDynamicSlotCutter.LIZ(arrayList6, arrayList3, nLETemplateModel);
                        MvThemeCreationData mvThemeCreationData2 = mvThemeCreationData;
                        if (nLETemplateModel != null && (arrayListLJLIIIL = nLETemplateModel.LJLIIIL()) != null) {
                            List<SVMediaItem> svSelectedTemplateMediaItemList = mvThemeCreationData2.smartVideoModel().getSvSelectedTemplateMediaItemList();
                            Iterator<NLETrackSlot> it3 = arrayListLJLIIIL.iterator();
                            while (it3.hasNext()) {
                                NLETrackSlot next4 = it3.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL2 = next4.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL2, "getMainSegment(...)");
                                String strLJIILL2 = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL2);
                                Iterator it4 = svSelectedTemplateMediaItemList.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        SVMediaItem sVMediaItem = (SVMediaItem) next;
                                        String source = sVMediaItem.getSource();
                                        if (source != null && source.length() != 0 && Intrinsics.areEqual(sVMediaItem.getMaterialId(), strLJIILL2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                SVMediaItem sVMediaItem2 = (SVMediaItem) next;
                                if (sVMediaItem2 != null) {
                                    long j = 1000;
                                    sVMediaItem2.setTargetStartTime(next4.LJIIJJI() / j);
                                    sVMediaItem2.setDuration(next4.getDuration() / j);
                                }
                            }
                        }
                    }
                }

                @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                public final void onError(int i, String str2) {
                    ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepare error,code = ");
                    sb.append(i);
                    sb.append(", message = ");
                    sb.append(str2);
                    C1G59.LJII(infiniFramework2, "restore", StringBuilderCache.release(sb));
                }
            });
            C1G59.LJIILJJIL(infiniFramework, "restore", "prepare start");
            nLETemplateSource.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareByNLETemplateSource end: cost = ");
            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
            sb.append("ms");
            C1G59.LJIILJJIL(infiniFramework, "restore", StringBuilderCache.release(sb));
            return;
        }
        Context contextLIZIZ2 = C765500Tth.LIZIZ();
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(566);
        Intrinsics.checkNotNullParameter(aFLambdaS348S0000000_50, "<set-?>");
        EffectManagerSingleton.LIZIZ = aFLambdaS348S0000000_50;
        TemplateSource templateSource = new TemplateSource(contextLIZIZ2, cutSource, null, str);
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
        C1G59.LIZLLL(infiniFramework2, "restore", "downloadLvTemplateModel start");
        templateSource.LLJJJJJIL(new C1787100wUr(new C1787160wUx(contextLIZIZ2, null)));
        long jUptimeMillis3 = SystemClock.uptimeMillis();
        TemplateSource.nativePrepare(templateSource.c, 1);
        templateSource.LLJJJJ(jUptimeMillis3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("downloadLvTemplateModel end: cost = ");
        sb2.append(SystemClock.uptimeMillis() - jUptimeMillis2);
        sb2.append("ms");
        C1G59.LJIILJJIL(infiniFramework2, "restore", StringBuilderCache.release(sb2));
        List<VideoSegment> listLLJJIJIIJIL = templateSource.LLJJIJIIJIL();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
        templateSource.LLJJLIIIJLLLLLLLZ(C1113650eye.LIZ(listLLJJIJIIJIL, arrayList));
        templateSource.LLJJL(C1113650eye.LIZIZ(arrayList2));
        CutSameConsumer.LIZ(nLEEditor.LJIIIZ(), templateSource.LLJJIII());
        nLEEditor.LJIIIZ().LJJLIIJ(CutSameJNI.CutSameConsumer_getRatio(C1389630m9m.LIZ(templateSource.LLJJIII())));
    }
}
