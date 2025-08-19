package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0QAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670220QAn implements C0Q8K {
    public C0Q80 a;
    public C0Q8P b;
    public IKtvRoomFeedView c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.InterfaceC669510Q7u
    public final void LJJZZI() {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIL() {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLILLLLZI(int i, int i2) {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLJI() {
    }

    @Override // X.InterfaceC669510Q7u
    public final String getFeedViewName() {
        return "MultiLinkKtvRoomFeedPreview";
    }

    @Override // X.InterfaceC669510Q7u
    public final HashMap<String, Object> getLinkSeatReuseUIProperty() {
        return null;
    }

    @Override // X.C0Q8K
    public final void LJIIIIZZ() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIIIZ() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LJIIIZ();
        }
    }

    @Override // X.C0Q8K
    public final void LJIIJJI() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LJIIJJI();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIJI() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LJIJI();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final FrameLayout.LayoutParams getKtvComponentLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    @Override // X.C0Q8K
    public final Object getCurrentSeiParseResultData() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            return iKtvRoomFeedView.getCurrentSeiParseResultData();
        }
        return null;
    }

    @Override // X.C0Q8K
    public final String getCurrentSingUserIdString() {
        String currentSingUserIdString;
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView == null || (currentSingUserIdString = iKtvRoomFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    @Override // X.C0Q8K
    public final HashMap<String, Object> getKtvEnterRoomExtraParam() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            return iKtvRoomFeedView.getKtvEnterRoomExtraParam();
        }
        return null;
    }

    @Override // X.C0Q8K
    public final Object getKtvSeiModelObject() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            return iKtvRoomFeedView.getKtvSeiModelObject();
        }
        return null;
    }

    @Override // X.InterfaceC669510Q7u
    public final View getViewCompat() {
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            return iKtvRoomFeedView.getViewCompat();
        }
        return null;
    }

    @Override // X.InterfaceC669510Q7u
    public final void release() {
        this.d.dispose();
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.reset();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LIZIZ() {
        C0Q80 c0q80 = this.a;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), "MultiLinkKtvRoomFeedPreview", "onViewHolderSelected", false);
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LIZIZ();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void onViewHolderUnSelected() {
        C0Q80 c0q80 = this.a;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), "MultiLinkKtvRoomFeedPreview", "onViewHolderUnSelected", false);
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.onViewHolderUnSelected();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJLI(JSONObject sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZ(String seiString) {
        Intrinsics.checkNotNullParameter(seiString, "seiString");
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LJIILJJIL(seiString);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZZIII(SeiAppData seiAppData) {
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.onSeiUpdated(seiAppData);
        }
    }

    @Override // X.C0Q8K
    public final void onKtvVideoStateChange(VideoStateSeiData seiData) {
        Intrinsics.checkNotNullParameter(seiData, "seiData");
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.onKtvVideoStateChange(seiData);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIIL(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        IKtvRoomFeedView iKtvRoomFeedView = this.c;
        if (iKtvRoomFeedView != null) {
            iKtvRoomFeedView.LLF(obj, syncKey);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJL(C0Q80 configOuterProvider, C0Q8P configInnerProvider) {
        IInteractFeedView ktvRoomFeedView;
        IRenderView renderView;
        Intrinsics.checkNotNullParameter(configOuterProvider, "configOuterProvider");
        Intrinsics.checkNotNullParameter(configInnerProvider, "configInnerProvider");
        this.a = configOuterProvider;
        this.b = configInnerProvider;
        C0Q8P c0q8p = null;
        configOuterProvider.a8(hashCode(), "MultiLinkKtvRoomFeedPreview", "initView", false);
        C0Q80 c0q80 = this.a;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        boolean z = !C666900Pz3.LIZ(c0q80.LJJLIIIJLJLI());
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            C0Q80 c0q802 = this.a;
            if (c0q802 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q802 = null;
            }
            Context context = c0q802.getContext();
            C0Q80 c0q803 = this.a;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q803 = null;
            }
            ktvRoomFeedView = iKtvService.getKtvRoomFeedView(context, z, c0q803.LJJLIIIJLJLI());
        } else {
            ktvRoomFeedView = null;
        }
        Intrinsics.checkNotNull(ktvRoomFeedView, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView");
        IKtvRoomFeedView iKtvRoomFeedView = (IKtvRoomFeedView) ktvRoomFeedView;
        this.c = iKtvRoomFeedView;
        if (iKtvRoomFeedView != null) {
            C0Q8P c0q8p2 = this.b;
            if (c0q8p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                c0q8p2 = null;
            }
            iKtvRoomFeedView.setDataMergeCenter(c0q8p2.LIZ());
        }
        IKtvRoomFeedView iKtvRoomFeedView2 = this.c;
        if (iKtvRoomFeedView2 != null) {
            C0Q80 c0q804 = this.a;
            if (c0q804 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q804 = null;
            }
            String enterFromMerge = c0q804.getEnterFromMerge();
            C0Q80 c0q805 = this.a;
            if (c0q805 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q805 = null;
            }
            iKtvRoomFeedView2.A0(enterFromMerge, c0q805.getEnterMethod());
        }
        IKtvRoomFeedView iKtvRoomFeedView3 = this.c;
        if (iKtvRoomFeedView3 != null) {
            C0Q80 c0q806 = this.a;
            if (c0q806 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q806 = null;
            }
            iKtvRoomFeedView3.updateRoom(c0q806.getRoom());
        }
        IKtvRoomFeedView iKtvRoomFeedView4 = this.c;
        if (iKtvRoomFeedView4 != null) {
            C0Q80 c0q807 = this.a;
            if (c0q807 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q807 = null;
            }
            iKtvRoomFeedView4.setLivePlayerContainerAbility(c0q807.LJJIIJZLJL());
        }
        IKtvRoomFeedView iKtvRoomFeedView5 = this.c;
        if (iKtvRoomFeedView5 != null) {
            C0Q80 c0q808 = this.a;
            if (c0q808 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q808 = null;
            }
            LivePlayerView livePlayerView = c0q808.getLivePlayerView();
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            iKtvRoomFeedView5.setLivePlayerView(renderView);
        }
        IKtvRoomFeedView iKtvRoomFeedView6 = this.c;
        if (iKtvRoomFeedView6 != null) {
            C0Q80 c0q809 = this.a;
            if (c0q809 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q809 = null;
            }
            iKtvRoomFeedView6.L0(c0q809.getMessageHub());
        }
        C0Q8P c0q8p3 = this.b;
        if (c0q8p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
        } else {
            c0q8p = c0q8p3;
        }
        Disposable disposableSubscribe = c0q8p.LIZ().LJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 159), 77));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }
}
