package Y;

import X.C1875200ymx;
import X.C1875260yn3;
import X.C1900550zRq;
import X.C1900570zRs;
import X.C1900660zS1;
import X.C2268221DjV;
import X.InterfaceC1900680zS3;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusicAlg;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateRepository;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.PanelEndStage;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class AOSubscribeS199S0300000_37 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<CXStickPointMusic> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS199S0300000_37 aOSubscribeS199S0300000_37, final ObservableEmitter emitter) {
        List<Asset> listEmptyList;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        if (!((GenericTemplateFetcherRequest) aOSubscribeS199S0300000_37.l0).LJ) {
            listEmptyList = ((DefaultGenericTemplateRepository) aOSubscribeS199S0300000_37.l1).LIZ.invoke();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1875260yn3 c1875260yn3 = (C1875260yn3) aOSubscribeS199S0300000_37.l2;
        final GenericTemplateFetcherRequest genericTemplateFetcherRequest = (GenericTemplateFetcherRequest) aOSubscribeS199S0300000_37.l0;
        final DefaultGenericTemplateRepository defaultGenericTemplateRepository = (DefaultGenericTemplateRepository) aOSubscribeS199S0300000_37.l1;
        appGenericTemplateService.LJIL(listEmptyList, c1875260yn3, new C1875200ymx() { // from class: X.0ynV
            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void onCancel() {
                ToolsLogUtil.d(C1098190eZi.LIZIZ, "fetchDefaultEffectList onCancel");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(new Throwable("onCancel"));
            }

            @Override // X.C1875200ymx, X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                CKGenericTemplateRecommendList cKGenericTemplateRecommendList;
                List<CKGenericTemplateModel> template;
                Intrinsics.checkNotNullParameter(response, "response");
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                Integer numValueOf = null;
                if (data_map != null) {
                    cKGenericTemplateRecommendList = data_map.get("effect");
                } else {
                    cKGenericTemplateRecommendList = null;
                }
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StickerSourceManager fetchDefaultEffectList onRecommendFinish request = ");
                sb.append(genericTemplateFetcherRequest);
                sb.append(", data size = ");
                if (cKGenericTemplateRecommendList != null && (template = cKGenericTemplateRecommendList.getTemplate()) != null) {
                    numValueOf = Integer.valueOf(template.size());
                }
                sb.append(numValueOf);
                ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                if (emitter.isDisposed()) {
                    return;
                }
                defaultGenericTemplateRepository.LIZJ.LJII.put("time_stamp_fetch_default_list_data_end", String.valueOf(System.currentTimeMillis()));
                emitter.onNext(response);
                emitter.onComplete();
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchDefaultEffectList onFail : errorCode = ");
                sb.append(i);
                sb.append(", failedResult: ");
                sb.append(errorMsg);
                ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
                defaultGenericTemplateRepository.LIZJ.LJIIL(i, System.currentTimeMillis(), PanelEndStage.WAIT_DEFAULT_LIST.getValue(), errorMsg);
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(new Throwable(errorMsg));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0zRo] */
    public static final void subscribe$0(AOSubscribeS199S0300000_37 aOSubscribeS199S0300000_37, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        CXStickPointMusic cXStickPointMusic = (CXStickPointMusic) aOSubscribeS199S0300000_37.l0;
        if (cXStickPointMusic != null) {
            CXStickPointMusicAlg cXStickPointMusicAlg = new CXStickPointMusicAlg();
            cXStickPointMusicAlg.setMusicId(cXStickPointMusic.getMusicId());
            cXStickPointMusic.setStickPointMusicAlg(cXStickPointMusicAlg);
            cXStickPointMusicAlg.setDefaultLocalUrl(cXStickPointMusic.getPath());
            cXStickPointMusicAlg.setDefaultLocalPath(C1900550zRq.LIZ(cXStickPointMusicAlg.getDefaultLocalUrl()));
            String extra = cXStickPointMusic.getExtra();
            if (!TextUtils.isEmpty(extra)) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(extra).optJSONObject("beats");
                    if (jSONObjectOptJSONObject != null) {
                        cXStickPointMusicAlg.setVeBeatsUrl(jSONObjectOptJSONObject.optString("audio_effect_onset"));
                        cXStickPointMusicAlg.setDownBeatsUrl(jSONObjectOptJSONObject.optString("merged_beats"));
                        cXStickPointMusicAlg.setNoStrengthBeatsUrl(jSONObjectOptJSONObject.optString("beats_tracker"));
                        cXStickPointMusicAlg.setDownBeatsPath(C1900550zRq.LIZ(cXStickPointMusicAlg.getDownBeatsUrl()));
                        cXStickPointMusicAlg.setVeBeatsPath(C1900550zRq.LIZ(cXStickPointMusicAlg.getVeBeatsUrl()));
                        cXStickPointMusicAlg.setNoStrengthBeatsPath(C1900550zRq.LIZ(cXStickPointMusicAlg.getNoStrengthBeatsUrl()));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cre.sti9.co.ut.sti18", "pamualgi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                try {
                    JSONObject jSONObjectOptJSONObject2 = new JSONObject(extra).optJSONObject("douyin_beats_info");
                    if (jSONObjectOptJSONObject2 != null) {
                        cXStickPointMusicAlg.setMinSeg(jSONObjectOptJSONObject2.optInt("min_video_num"));
                        cXStickPointMusicAlg.setMaxSeg(jSONObjectOptJSONObject2.optInt("max_video_num"));
                        cXStickPointMusicAlg.setAlgType(jSONObjectOptJSONObject2.optInt("type"));
                        cXStickPointMusicAlg.setManModeBeatsUrl(jSONObjectOptJSONObject2.optString("man_made_beats"));
                        cXStickPointMusicAlg.setManModeBeatsPath(C1900550zRq.LIZ(cXStickPointMusicAlg.getManModeBeatsUrl()));
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.cre.sti9.co.ut.sti18", "pamualgi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        final C1900570zRs c1900570zRs = (C1900570zRs) aOSubscribeS199S0300000_37.l1;
        final Context context = (Context) aOSubscribeS199S0300000_37.l2;
        CXStickPointMusic musicModel = (CXStickPointMusic) aOSubscribeS199S0300000_37.l0;
        final ?? r1 = new InterfaceC1900680zS3() { // from class: X.0zRo
            @Override // X.InterfaceC1900680zS3
            public final void LIZ(CXStickPointMusic musicModel2, boolean z) {
                Intrinsics.checkNotNullParameter(musicModel2, "musicModel");
                if (!z) {
                    emitter.onError(new Exception("music download failed"));
                }
            }

            @Override // X.InterfaceC1900680zS3
            public final void LIZIZ(CXStickPointMusic musicModel2, boolean z) {
                Intrinsics.checkNotNullParameter(musicModel2, "musicModel");
                if (!z) {
                    emitter.onError(new Exception("algorithm download failed"));
                } else {
                    emitter.onNext(musicModel2);
                    emitter.onComplete();
                }
            }
        };
        c1900570zRs.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        c1900570zRs.LIZ(new C1900660zS1() { // from class: X.0zS7
            /* JADX WARN: Type inference failed for: r1v1, types: [X.0zS1, X.0zS4] */
            @Override // X.C1900660zS1, X.InterfaceC1900680zS3
            public final void LIZ(final CXStickPointMusic musicModel2, boolean z) {
                Intrinsics.checkNotNullParameter(musicModel2, "musicModel");
                if (z) {
                    InterfaceC1900680zS3 interfaceC1900680zS3 = r1;
                    if (interfaceC1900680zS3 != null) {
                        interfaceC1900680zS3.LIZ(musicModel2, true);
                    }
                    final C1900570zRs c1900570zRs2 = c1900570zRs;
                    Context context2 = context;
                    final InterfaceC1900680zS3 interfaceC1900680zS32 = r1;
                    final ?? r12 = new C1900660zS1() { // from class: X.0zS4
                        @Override // X.C1900660zS1, X.InterfaceC1900680zS3
                        public final void LIZIZ(CXStickPointMusic musicModel3, boolean z2) {
                            Intrinsics.checkNotNullParameter(musicModel3, "musicModel");
                            InterfaceC1900680zS3 interfaceC1900680zS33 = interfaceC1900680zS32;
                            if (interfaceC1900680zS33 != null) {
                                interfaceC1900680zS33.LIZIZ(musicModel3, z2);
                            }
                        }
                    };
                    c1900570zRs2.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    if (musicModel2.getStickPointMusicAlg() == null) {
                        r12.LIZIZ(musicModel2, false);
                        return;
                    }
                    C1900730zS8 c1900730zS8 = new C1900730zS8(c1900570zRs2);
                    c1900730zS8.LJFF = new InterfaceC1900780zSD() { // from class: X.0zS6
                        @Override // X.InterfaceC1900780zSD
                        public final void LIZ(CXStickPointMusicAlg cXStickPointMusicAlg2, boolean z2) {
                            Boolean boolValueOf;
                            if (z2) {
                                if (cXStickPointMusicAlg2 != null) {
                                    boolValueOf = Boolean.valueOf(cXStickPointMusicAlg2.existOnSetAlgFile());
                                } else {
                                    boolValueOf = null;
                                }
                                Intrinsics.checkNotNull(boolValueOf);
                                if (boolValueOf.booleanValue()) {
                                    InterfaceC1900680zS3 interfaceC1900680zS33 = r12;
                                    if (interfaceC1900680zS33 != null) {
                                        interfaceC1900680zS33.LIZIZ(musicModel2, true);
                                        return;
                                    }
                                    return;
                                }
                                C1900570zRs c1900570zRs3 = c1900570zRs2;
                                CXStickPointMusic cXStickPointMusic2 = musicModel2;
                                final InterfaceC1900680zS3 interfaceC1900680zS34 = r12;
                                c1900570zRs3.LIZIZ(cXStickPointMusic2, new C1900660zS1() { // from class: X.0zS5
                                    @Override // X.C1900660zS1, X.InterfaceC1900680zS3
                                    public final void LIZIZ(CXStickPointMusic avMusic, boolean z3) {
                                        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
                                        InterfaceC1900680zS3 interfaceC1900680zS35 = interfaceC1900680zS34;
                                        if (interfaceC1900680zS35 != null) {
                                            interfaceC1900680zS35.LIZIZ(avMusic, z3);
                                        }
                                    }
                                });
                                return;
                            }
                            C1900570zRs c1900570zRs4 = c1900570zRs2;
                            CXStickPointMusic cXStickPointMusic3 = musicModel2;
                            final InterfaceC1900680zS3 interfaceC1900680zS35 = r12;
                            c1900570zRs4.LIZIZ(cXStickPointMusic3, new C1900660zS1() { // from class: X.0zSC
                                @Override // X.C1900660zS1, X.InterfaceC1900680zS3
                                public final void LIZIZ(CXStickPointMusic avMusic, boolean z3) {
                                    Intrinsics.checkNotNullParameter(avMusic, "avMusic");
                                    InterfaceC1900680zS3 interfaceC1900680zS36 = interfaceC1900680zS35;
                                    if (interfaceC1900680zS36 != null) {
                                        interfaceC1900680zS36.LIZIZ(avMusic, z3);
                                    }
                                }
                            });
                        }
                    };
                    CXStickPointMusicAlg stickPointMusicAlg = musicModel2.getStickPointMusicAlg();
                    if (stickPointMusicAlg == null) {
                        InterfaceC1900780zSD interfaceC1900780zSD = c1900730zS8.LJFF;
                        if (interfaceC1900780zSD == null) {
                            return;
                        }
                        interfaceC1900780zSD.LIZ(stickPointMusicAlg, c1900730zS8.LJII);
                        return;
                    }
                    c1900730zS8.LJI = stickPointMusicAlg;
                    c1900730zS8.LIZIZ = context2;
                    c1900730zS8.LJII = false;
                    c1900730zS8.LIZLLL.clear();
                    c1900730zS8.LJ.clear();
                    c1900730zS8.LIZJ = 0;
                    if (!TextUtils.isEmpty(stickPointMusicAlg.getVeBeatsUrl())) {
                        c1900730zS8.LIZLLL.add(stickPointMusicAlg.getVeBeatsUrl());
                        c1900730zS8.LJ.add(stickPointMusicAlg.getVeBeatsPath());
                        c1900730zS8.LJIIIIZZ.add("ve-beats");
                    }
                    if (!TextUtils.isEmpty(stickPointMusicAlg.getDownBeatsUrl())) {
                        c1900730zS8.LIZLLL.add(stickPointMusicAlg.getDownBeatsUrl());
                        c1900730zS8.LJ.add(stickPointMusicAlg.getDownBeatsPath());
                        c1900730zS8.LJIIIIZZ.add("down-beats");
                    }
                    if (!TextUtils.isEmpty(stickPointMusicAlg.getNoStrengthBeatsUrl())) {
                        c1900730zS8.LIZLLL.add(stickPointMusicAlg.getNoStrengthBeatsUrl());
                        c1900730zS8.LJ.add(stickPointMusicAlg.getNoStrengthBeatsPath());
                        c1900730zS8.LJIIIIZZ.add("no-strength-beats");
                    }
                    if (!TextUtils.isEmpty(stickPointMusicAlg.getManModeBeatsUrl())) {
                        c1900730zS8.LIZLLL.add(stickPointMusicAlg.getManModeBeatsUrl());
                        c1900730zS8.LJ.add(stickPointMusicAlg.getManModeBeatsPath());
                        c1900730zS8.LJIIIIZZ.add("man_mode");
                    }
                    if (c1900730zS8.LIZLLL.size() == 0) {
                        InterfaceC1900780zSD interfaceC1900780zSD2 = c1900730zS8.LJFF;
                        if (interfaceC1900780zSD2 == null) {
                            return;
                        }
                        interfaceC1900780zSD2.LIZ(stickPointMusicAlg, c1900730zS8.LJII);
                        return;
                    }
                    c1900730zS8.LIZ();
                    return;
                }
                InterfaceC1900680zS3 interfaceC1900680zS33 = r1;
                if (interfaceC1900680zS33 == null) {
                    return;
                }
                interfaceC1900680zS33.LIZ(musicModel2, false);
            }
        }, musicModel);
    }

    public AOSubscribeS199S0300000_37(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
