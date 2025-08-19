package X;

import O.O;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWV, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RWV extends BaseStickerViewHolder<Effect> implements View.OnClickListener {
    public final EffectResourceStickerView a;
    public final InterfaceC700130RRo b;
    public InterfaceC1825220xUL<Effect> c;
    public InterfaceC696770REq d;
    public C0RWY e;

    public final void i2(boolean z) throws Resources.NotFoundException {
        this.a.setCustomSelected(z);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void enableItemTouchScale(boolean z, float f) {
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new ViewOnTouchListenerC1018903rs(f, this.a));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, null);
        }
    }

    public final void j2(String str, final boolean z) {
        View view = this.itemView;
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0RWX
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setSelected(z);
            }
        });
        new StringBuilder();
        view.setContentDescription(O.C(str, "按钮"));
    }

    public void k2(CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.b.LJJIJ()) {
            return;
        }
        int i = C0RWU.LIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                if (i == 5) {
                    if (num == null) {
                        this.a.LJIL();
                        return;
                    } else {
                        this.a.LJIJJ(num.intValue());
                        return;
                    }
                }
                throw new NoWhenBranchMatchedException();
            }
            this.a.LJIJJLI();
            return;
        }
        this.a.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public void bindStateActual(Effect data, CommonDataState state, Integer num) {
        String effectId;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        String effectId2 = data.getEffectId();
        Effect data2 = getData();
        if (data2 != null) {
            effectId = data2.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            return;
        }
        k2(state, num);
        C0RWY c0rwy = this.e;
        if (c0rwy != null && c0rwy.LIZ(this.b.getCurrentEffect(), data)) {
            j2(data.getName(), true);
            C1369740ldh.LJI(this.a, true);
        } else {
            j2(data.getName(), false);
            C1369740ldh.LJI(this.a, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RWV(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, InterfaceC1825220xUL<Effect> viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = stickerImageView;
        this.b = stickerDataManager;
        this.c = viewModel;
        this.e = new C0RWY() { // from class: X.0RWW
            @Override // X.C0RWY
            public final boolean LIZ(Effect effect, Effect effect2) {
                if (C701110RVi.LJII(this.LIZ.b, effect2) && !C699860RQn.LJIIJJI(effect2)) {
                    return true;
                }
                return false;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        stickerImageView.setShowDownloadIcon(true);
    }
}
