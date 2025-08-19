package X;

import Y.AObjectS119S0000000_25;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.bridge.IMusicDownloaderService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.tools.download.EffectDownloaderImpl;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.prop.ReusePropPreloadUtils;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailMusicCutAB;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0kx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343360kx9 implements InterfaceC1342010kuy, InterfaceC542830LAo {
    public C0GU1 LIZ;
    public boolean LIZIZ;
    public ArrayList<String> LIZJ;
    public String LIZLLL;
    public int LJ;
    public DoubleBallLoadingDialog LJFF;
    public boolean LJI;
    public final Context LJII;
    public Music LJIIIIZZ;
    public Effect LJIIIZ;
    public Effect LJIIJ;
    public final String LJIIJJI;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public final String LJIIZILJ;
    public boolean LJIJ;
    public InterfaceC1343590kxW LJIJI;
    public InterfaceC1343620kxZ LJIJJ;
    public InterfaceC1343580kxV LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public long LJJIIZI;
    public long LJJIJ;
    public InterfaceC1343540kxR LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public Aweme LJJIJL;
    public String LJJIJLIJ;
    public RecordConfig LJJIZ;
    public ReuseMobParamModel LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public boolean LJJJJIZL;
    public boolean LJJJJJ;
    public LoraUgcPrompt LJJJJJL;
    public String LJJJJL;
    public AiPortraitModelListResponse LJJJJLI;
    public boolean LJJJJLL;
    public String LJJJJZ;
    public InterfaceC1343610kxY LJJJLIIL;
    public String LJJJLL;
    public boolean LJJJLZIJ;
    public AIGCUgcFusionToolsData LJJJZ;
    public String LJJL;
    public String LJIIL = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public String LJJIII = "";
    public boolean LJJIIZ = true;
    public boolean LJJIL = true;
    public String LJJJ = "";
    public String LJJJI = "";
    public String LJJJJZI = "prop_page_edit";
    public final C1344060kyH LJJLI = new C1344060kyH(this);
    public final C1343440kxH LJJLIIIIJ = new IFetchEffectListListener() { // from class: X.0kxH
        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
        public final void onFail(ExceptionResult exceptionResult) {
            this.LIZ.LJJLIIIJJI.onFail(null, exceptionResult);
            DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZ.LJFF;
            if (doubleBallLoadingDialog != null) {
                doubleBallLoadingDialog.dismiss();
                this.LIZ.LJFF = null;
            }
        }

        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
        public final void onSuccess(List<Effect> list) {
            String str;
            Map<String, String> mapLJJIIZI = this.LIZ.LJJIIZI();
            C1343360kx9 c1343360kx9 = this.LIZ;
            ArrayList<String> arrayList = c1343360kx9.LIZJ;
            if (arrayList != null) {
                str = arrayList.get(c1343360kx9.LJ);
            } else {
                str = null;
            }
            this.LIZ.LJJIJIIJIL().LIZ(mapLJJIIZI, this.LIZ.LJJLIIIJ, null, str);
        }
    };
    public final C1343390kxC LJJLIIIJ = new C1343390kxC(this);
    public final C1343460kxJ LJJLIIIJILLIZJL = new InterfaceC1343690kxg() { // from class: X.0kxJ
        @Override // X.InterfaceC1343690kxg
        public final void onStart(Effect effect) {
        }

        @Override // X.InterfaceC1343690kxg
        public final void LIZIZ(C1343680kxf c1343680kxf) {
            InterfaceC1343580kxV interfaceC1343580kxV = this.LIZ.LJIJJLI;
            if (interfaceC1343580kxV != null) {
                interfaceC1343580kxV.onFail();
            }
        }

        @Override // X.InterfaceC1343690kxg
        public final void LIZJ(C1343680kxf c1343680kxf) {
            C1343360kx9 c1343360kx9 = this.LIZ;
            c1343360kx9.LJI = true;
            Lazy lazy = ReusePropPreloadUtils.LIZ;
            ((IExternalService) ReusePropPreloadUtils.LIZ.getValue()).abilityService().effectService().preloadHintIconIfNeed(c1343360kx9.LJIIIZ);
            C1343360kx9 c1343360kx92 = this.LIZ;
            Effect effect = c1343680kxf.LJ;
            c1343360kx92.LJIIIZ = effect;
            InterfaceC1343580kxV interfaceC1343580kxV = c1343360kx92.LJIJJLI;
            if (interfaceC1343580kxV != null) {
                interfaceC1343580kxV.LIZ(effect);
            }
            this.LIZ.LJJIJIIJIL = c1343680kxf.LIZ;
        }

        @Override // X.InterfaceC1343690kxg
        public final void LIZ(int i, Effect effect, Long l) {
            this.LIZ.LJIIIZ = effect;
        }
    };
    public final C1343400kxD LJJLIIIJJI = new C1343400kxD(this);
    public Long LJJLIIIJJIZ = 0L;

    @Override // X.InterfaceC1342010kuy
    public final void LJIIL() {
        this.LJJIL = false;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIJJLI() {
        this.LJIL = false;
    }

    @Override // X.InterfaceC1342010kuy
    public final void release() {
        InterfaceC1343540kxR interfaceC1343540kxR = this.LJJIJIIJI;
        if (interfaceC1343540kxR != null) {
            interfaceC1343540kxR.dispose();
        }
    }

    public final Map<String, String> LJJIIZI() {
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, this.LJJII);
        if (!TextUtils.isEmpty(this.LJJIII)) {
            map.put("grade_key", this.LJJIII);
        }
        return map;
    }

    public final int LJJIJIIJI() {
        RecordConfig recordConfig = this.LJJIZ;
        if (recordConfig != null && recordConfig.getActivityVideoType() != null) {
            return this.LJJIZ.getActivityVideoType().intValue();
        }
        return -1;
    }

    public final String LJJIJL() {
        if ("coin_task".equals(this.LJIIJJI)) {
            return "prop_page";
        }
        if (!TextUtils.isEmpty(this.LJIILL)) {
            return this.LJIILL;
        }
        return this.LJIIJJI;
    }

    public final InterfaceC1343540kxR LJJIJIIJIL() {
        IMusicDownloaderService iMusicDownloaderServiceLIZJ;
        MusicModel musicModelConvertToMusicModel;
        if (this.LJJIJIIJI == null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDownloaderService.class, false);
            if (serviceFromMap != null) {
                iMusicDownloaderServiceLIZJ = (IMusicDownloaderService) serviceFromMap;
            } else {
                iMusicDownloaderServiceLIZJ = EffectDownloaderImpl.LIZJ();
            }
            Context context = this.LJII;
            String str = this.LIZJ.get(0);
            Music music = this.LJIIIIZZ;
            if (music == null) {
                musicModelConvertToMusicModel = null;
            } else {
                musicModelConvertToMusicModel = music.convertToMusicModel();
            }
            this.LJJIJIIJI = iMusicDownloaderServiceLIZJ.LIZ(context, str, musicModelConvertToMusicModel);
        }
        return this.LJJIJIIJI;
    }

    public final String LJJIJIL() {
        if (!TextUtils.isEmpty(this.LJIIZILJ)) {
            return this.LJIIZILJ;
        }
        Aweme aweme = this.LJJIJL;
        if (aweme != null) {
            if (!TextUtils.isEmpty(aweme.getRepostGroupId())) {
                return this.LJJIJL.getRepostGroupId();
            }
            if (!TextUtils.isEmpty(this.LJJIJL.getAid())) {
                return this.LJJIJL.getAid();
            }
            return null;
        }
        RecordConfig recordConfig = this.LJJIZ;
        if (recordConfig != null && !TextUtils.isEmpty(recordConfig.getLastGroupId())) {
            return this.LJJIZ.getLastGroupId();
        }
        return null;
    }

    public final RecordConfig.Builder LJJIJ() {
        Integer intOrNull;
        RecordConfig recordConfigBuild = this.LJJIZ;
        if (recordConfigBuild == null) {
            recordConfigBuild = new RecordConfig.Builder().build();
        }
        RecordConfig.Builder builder = new RecordConfig.Builder(recordConfigBuild);
        builder.shootWay(this.LJIIJJI);
        builder.shootEnterFrom(LJJIJL());
        builder.creationId(this.LJIIL);
        builder.startRecordTime(this.LJJIIZI);
        builder.translationType(7);
        builder.prepareFilter(true);
        builder.clearDialogShowNeeded(Boolean.valueOf(this.LJJIL));
        builder.newSelectedMethod(this.LJJIJIL);
        builder.hasFriendLabel(this.LJJIIJ);
        builder.stickerParams(LJJIIZI());
        builder.enterFrom(C688270QsQ.LIZ);
        builder.propCreator(this.LJJIIJZLJL);
        builder.shootPreviousPage(this.LJJJ);
        builder.templateType(this.LJJJI);
        builder.lastGroupId(LJJIJIL());
        builder.propReqId(this.LJJIJLIJ);
        String str = this.LJIILIIL;
        if (str != null) {
            builder.musicOrigin(str);
        }
        if (!TextUtils.isEmpty(this.LJIILLIIL)) {
            HashMap map = new HashMap();
            map.put("shoot_enter_prop_detail_method", this.LJIILLIIL);
            builder.passThroughMobParams(map);
        }
        if (!TextUtils.isEmpty(C688270QsQ.LIZIZ)) {
            builder.enterMethod(C688270QsQ.LIZIZ);
        } else {
            RecordConfig recordConfig = this.LJJIZ;
            if (recordConfig != null) {
                builder.enterMethod(recordConfig.getEnterMethod());
            }
        }
        Aweme aweme = this.LJJIJL;
        if (aweme != null) {
            InteractStickerStruct flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme);
            if (flashMobSticker != null || (C1337920koN.LIZ() && (flashMobSticker = C1338050koa.LIZ(this.LJJIJL)) != null)) {
                RecordConfig.Companion.flashMobStickerJoinMode(builder, flashMobSticker);
            }
            TrendsDetailMusicCutAB.Config config = TrendsDetailMusicCutAB.LIZ;
            if (TrendsDetailMusicCutAB.LIZ(this.LJJIJL)) {
                String str2 = this.LJJIJL.getUploadMiscInfoStruct().musicBeginTime;
                if (!TextUtils.isEmpty(str2) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                    builder.musicCutStart(intOrNull.intValue());
                }
            }
            if (!TextUtils.isEmpty(this.LJJIJL.followMaterialInfo)) {
                builder.followMaterialInfo(this.LJJIJL.followMaterialInfo);
            }
        }
        return builder;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LIZ(Music music) {
        this.LJIIIIZZ = music;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LIZIZ(String str) {
        this.LJJIJIL = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LIZLLL(String str) {
        this.LJJJLL = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJ(InterfaceC1343610kxY interfaceC1343610kxY) {
        this.LJJJLIIL = interfaceC1343610kxY;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJFF(boolean z) {
        this.LJJIIZ = z;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJI(String str) {
        this.LJJIJLIJ = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJII(boolean z) {
        this.LJJJJLL = z;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIIIIZZ(String str) {
        this.LJIILL = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIIIZ(InterfaceC1343590kxW interfaceC1343590kxW) {
        this.LJIJI = interfaceC1343590kxW;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIIJ(boolean z) {
        this.LJJ = z;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIIJJI(String str) {
        this.LJIILIIL = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIILIIL(ReuseMobParamModel reuseMobParamModel) {
        this.LJJJIL = reuseMobParamModel;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIILJJIL(C1344410kyq c1344410kyq) {
        this.LJIJJ = c1344410kyq;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIILL(String str) {
        this.LJJJI = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIILLIIL(boolean z) {
        this.LJJI = z;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIJ(String str) {
        this.LJJJJI = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIJI(AiPortraitModelListResponse aiPortraitModelListResponse) {
        this.LJJJJLI = aiPortraitModelListResponse;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIJJ(String str) {
        this.LJJJ = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIL(RecordConfig recordConfig) {
        this.LJJIZ = recordConfig;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJJI(String str) {
        this.LJIILLIIL = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJJIFFI(String str) {
        this.LJJJJ = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJJII(AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        this.LJJJZ = aIGCUgcFusionToolsData;
    }

    @Override // X.InterfaceC1342010kuy
    public final void setAweme(Aweme aweme) {
        this.LJJIJL = aweme;
    }

    @Override // X.InterfaceC1342010kuy
    public final void setCreationId(String str) {
        this.LJIIL = str;
    }

    @Override // X.InterfaceC1342010kuy
    public final C1343360kx9 setEnterFrom(String str) {
        this.LJIILJJIL = str;
        return this;
    }

    public final void LJJIIJZLJL(ArrayList<String> arrayList) {
        LJJIII(arrayList, null, true, false, false, false, null, null);
    }

    public final void LJJIIJ(int i) {
        Context context;
        if (this.LJFF != null && (context = this.LJII) != null && (context instanceof Activity) && !((Activity) context).isFinishing() && this.LJFF.isShowing()) {
            this.LJFF.setProgress(i);
        }
    }

    public final void LJJIIZ(final Runnable runnable) {
        IExternalService orDefault = IExternalService.Companion.getOrDefault();
        if (this.LJJJJLL && this.LJJJJLI == null) {
            orDefault.aiCreationService().loadLoraMultiPortraitDataList("prop_detail", new C0GFA() { // from class: X.0kxS
                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                }

                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    this.LIZIZ.LJJJJLI = aiPortraitModelListResponse;
                    runnable.run();
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    this.LIZIZ.LJJJJLI = aiPortraitModelListResponse;
                    runnable.run();
                }
            });
        } else {
            runnable.run();
        }
    }

    public final Effect LJJIJLIJ(String str) {
        Effect effect = this.LJIIIZ;
        if (effect != null && effect.getEffect_id() != null && this.LJIIIZ.getEffect_id().equalsIgnoreCase(str)) {
            return this.LJIIIZ;
        }
        Effect effect2 = this.LJIIJ;
        if (effect2 != null && effect2.getEffect_id() != null && this.LJIIJ.getEffect_id().equalsIgnoreCase(str)) {
            return this.LJIIJ;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r8) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1343360kx9.LJJIZ(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJIIZILJ(ArrayList arrayList, Map map) {
        this.LJJII = (String) map.get(Scene.SCENE_SERVICE);
        this.LJJIII = (String) map.get("grade_key");
        LJJIII(arrayList, null, false, false, false, false, null, null);
    }

    public final void LJJIL(final String str, final String str2, final Effect effect) {
        String str3;
        if (str == null && effect == null) {
            return;
        }
        if (TextUtils.isEmpty(this.LJIIJJI)) {
            str3 = "resue_sticker";
        } else {
            str3 = this.LJIIJJI;
        }
        IExternalService.Companion.getOrDefault().asyncServiceWithActivity(this.LJII, str3, new SimpleServiceLoadCallback() { // from class: X.0kxG
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                String strRelease;
                C1343360kx9 c1343360kx9 = this.LIZLLL;
                if (c1343360kx9.LJII instanceof Activity) {
                    if (c1343360kx9.LJIIIIZZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZLLL.LJIIIIZZ.getId());
                        sb.append("");
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = null;
                    }
                    RecordConfig recordConfigBuild = this.LIZLLL.LJJIJ().build();
                    String str4 = str2;
                    if (str4 != null) {
                        recordConfigBuild.setEnterFrom(str4);
                    }
                    if (strRelease != null) {
                        recordConfigBuild.setMusicId(strRelease);
                    }
                    IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                    C1343360kx9 c1343360kx92 = this.LIZLLL;
                    Context activity = c1343360kx92.LJII;
                    Effect effect2 = effect;
                    String str5 = str;
                    String str6 = str2;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    iRecordServiceRecordService.startNoteImageTemplate((Activity) activity, effect2, str5, CreationDslKt.creation(new ALambdaS34S2100000_12(strRelease, c1343360kx92, str6, 17)));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0kxH] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0kxJ] */
    public C1343360kx9(Context context, String str, String str2) {
        this.LJII = context;
        this.LJIIJJI = str;
        this.LJIIZILJ = str2;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJJ(boolean z, boolean z2, LoraUgcPrompt loraUgcPrompt, String str, String str2, String str3) {
        this.LJJJJIZL = z;
        this.LJJJJJ = z2;
        this.LJJJJJL = loraUgcPrompt;
        this.LJJJJL = str;
        this.LJJJJZ = str2;
        this.LJJJJZI = str3;
    }

    @Override // X.InterfaceC1342010kuy
    public final void LIZJ(ArrayList arrayList, String str, String str2, boolean z, int i, Bundle bundle, InterfaceC1343580kxV interfaceC1343580kxV) {
        String string;
        String string2;
        this.LJJIFFI = str;
        this.LJJII = str2;
        this.LJJIIJ = i;
        if (bundle != null) {
            this.LJJIIJZLJL = bundle.getInt("prop_creator", 0);
        }
        this.LJJIIZ = !z;
        if (bundle != null) {
            string = bundle.getString("extra_customized_prop_id");
            if (bundle.containsKey("shoot_enter_from")) {
                this.LJIILL = bundle.getString("shoot_enter_from");
            }
            string2 = bundle.getString("extra_effect_social_data");
        } else {
            string = null;
            string2 = null;
        }
        LJJIII(arrayList, string, false, false, z, false, interfaceC1343580kxV, string2);
    }

    @Override // X.InterfaceC1342010kuy
    public final void LJJIII(final ArrayList<String> arrayList, final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final InterfaceC1343580kxV interfaceC1343580kxV, final String str2) {
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LJII);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Void>() { // from class: X.0kxA
            /* JADX WARN: Removed duplicated region for block: B:101:0x0254  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0264  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x02a6  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x02ba  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Void invoke(com.ss.android.ugc.aweme.services.IExternalService r29) {
                /*
                    Method dump skipped, instructions count: 957
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1343370kxA.invoke(java.lang.Object):java.lang.Object");
            }
        }).onFailure(new AObjectS119S0000000_25(3));
    }
}
