package X;

import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectListListener;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.Map;

/* renamed from: X.1FfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316551FfG {
    public boolean LIZ;
    public EffectManager LIZIZ;

    public static Map LJIIJ() {
        return AVServiceImpl.LIZ().effectService().getPoiLastMap();
    }

    public static ExceptionResult LJIIIIZZ() {
        ExceptionResult exceptionResult = new ExceptionResult(new RuntimeException());
        exceptionResult.setErrorCode(-1);
        exceptionResult.setMsg("effect sdk manager init failed");
        return exceptionResult;
    }

    public static com.ss.ugc.effectplatform.model.ExceptionResult LJIIIZ() {
        com.ss.ugc.effectplatform.model.ExceptionResult exceptionResult = new com.ss.ugc.effectplatform.model.ExceptionResult(new RuntimeException());
        exceptionResult.LIZ = -1;
        exceptionResult.LIZIZ = "effect sdk manager init failed";
        return exceptionResult;
    }

    public final void LIZIZ(String str, ICheckChannelListener iCheckChannelListener) {
        if (!this.LIZ) {
            iCheckChannelListener.checkChannelFailed(LJIIIIZZ());
            return;
        }
        EffectManager effectManager = this.LIZIZ;
        if (effectManager != null) {
            effectManager.checkPanelIsUpdate(str, LJIIJ(), new C432710GrC(iCheckChannelListener));
        }
    }

    public final void LIZJ(String str, ICheckChannelListener iCheckChannelListener) {
        if (!this.LIZ) {
            iCheckChannelListener.checkChannelFailed(LJIIIIZZ());
            return;
        }
        EffectManager effectManager = this.LIZIZ;
        if (effectManager != null) {
            effectManager.checkedEffectListUpdate(str, LJIIJ(), new C432710GrC(iCheckChannelListener));
        }
    }

    public final void LJFF(String str, IFetchEffectChannelListener iFetchEffectChannelListener) {
        if (!this.LIZ) {
            iFetchEffectChannelListener.onFail(LJIIIIZZ());
        } else {
            this.LIZIZ.fetchEffectListFromCache(str, iFetchEffectChannelListener);
        }
    }

    public final void LIZ(String str, String str2, ICheckChannelListener iCheckChannelListener) {
        if (!this.LIZ) {
            iCheckChannelListener.checkChannelFailed(LJIIIIZZ());
            return;
        }
        EffectManager effectManager = this.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.checkCategoryIsUpdate(str, str2, LJIIJ(), new C432710GrC(iCheckChannelListener));
    }

    public final void LJ(IFetchEffectChannelListener iFetchEffectChannelListener, String str, boolean z) {
        C1370530ley c1370530ley = new C1370530ley(str, new MobEventFetchEffectListListener(str, false, iFetchEffectChannelListener));
        if (!this.LIZ) {
            c1370530ley.onFail(LJIIIIZZ());
            return;
        }
        EffectManager effectManager = this.LIZIZ;
        if (effectManager != null) {
            effectManager.fetchEffectList(str, z, c1370530ley);
        }
    }

    public final void LJII(final int i, final int i2, final IFetchPanelInfoListener iFetchPanelInfoListener, final String str, final String str2, final boolean z, final boolean z2) {
        if (!this.LIZ) {
            iFetchPanelInfoListener.onFail(LJIIIIZZ());
            return;
        }
        IFetchPanelInfoListener iFetchPanelInfoListenerLIZIZ = new IFetchPanelInfoListener() { // from class: X.1Ffr
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                iFetchPanelInfoListener.onSuccess(panelInfoModel);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult exceptionResult) {
                C2316551FfG c2316551FfG = this.LJII;
                String str3 = str;
                boolean z3 = z;
                c2316551FfG.LJI(i, i2, iFetchPanelInfoListener, str3, str2, z3, false, z2);
            }
        };
        if (!(iFetchPanelInfoListener instanceof C1370510lew)) {
            iFetchPanelInfoListenerLIZIZ = C1370510lew.LIZIZ(str, iFetchPanelInfoListenerLIZIZ, true, z, false, z2);
        }
        if (z2) {
            this.LIZIZ.fetchPanelInfoPagingFromCache(str, str2, i, i2, 0, "", iFetchPanelInfoListenerLIZIZ);
        } else {
            this.LIZIZ.fetchPanelInfoFromCache(str, z, str2, i, i2, iFetchPanelInfoListenerLIZIZ);
        }
    }

    public final void LJI(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String str, String str2, boolean z, boolean z2, boolean z3) {
        IFetchPanelInfoListener iFetchPanelInfoListenerLIZIZ = iFetchPanelInfoListener;
        if (!this.LIZ) {
            iFetchPanelInfoListenerLIZIZ.onFail(LJIIIIZZ());
            return;
        }
        String str3 = str;
        if (!(iFetchPanelInfoListenerLIZIZ instanceof C1370510lew)) {
            str3 = str3;
            iFetchPanelInfoListenerLIZIZ = C1370510lew.LIZIZ(str3, iFetchPanelInfoListenerLIZIZ, z2, z, false, z3);
        }
        if (z3) {
            this.LIZIZ.fetchPanelInfoPaging(str3, str2, i, i2, 0, "", null, iFetchPanelInfoListenerLIZIZ);
        } else {
            this.LIZIZ.fetchPanelInfo(str3, z, str2, i, i2, iFetchPanelInfoListenerLIZIZ);
        }
    }

    public final void LIZLLL(final int i, final int i2, final int i3, IFetchCategoryEffectListener iFetchCategoryEffectListener, String str, String str2, final String str3, Map map, boolean z) {
        final IFetchCategoryEffectListener iFetchCategoryEffectListenerLIZ = iFetchCategoryEffectListener;
        if (!this.LIZ) {
            iFetchCategoryEffectListenerLIZ.onFail(LJIIIIZZ());
            return;
        }
        if (this.LIZIZ == null) {
            return;
        }
        final String str4 = str2;
        final String str5 = str;
        if (!(iFetchCategoryEffectListenerLIZ instanceof C1370560lf1)) {
            str5 = str5;
            str4 = str4;
            iFetchCategoryEffectListenerLIZ = C1370560lf1.LIZ(str5, str4, i, i2, iFetchCategoryEffectListenerLIZ, z, true, false, map);
        }
        if (z) {
            this.LIZIZ.fetchCategoryEffectFromCache(str5, str4, i, i2, i3, str3, new IFetchCategoryEffectListener() { // from class: X.1Ffn
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    iFetchCategoryEffectListenerLIZ.onSuccess(categoryPageModel);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                public final void onFail(ExceptionResult exceptionResult) {
                    this.LIZIZ.fetchCategoryEffect(str5, str4, i, i2, i3, str3, iFetchCategoryEffectListenerLIZ);
                }
            });
            return;
        }
        this.LIZIZ.fetchCategoryEffect(str5, str4, i, i2, i3, str3, map, iFetchCategoryEffectListenerLIZ);
    }
}
