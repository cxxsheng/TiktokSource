package X;

import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.effect.impl.XrStickerFilterByLabelsSetting;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.CircleProgressView;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825020xU1 extends C0RWV {
    public Disposable f;
    public boolean g;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            l2(this, view);
        } else {
            OperateMonitor.onClick(view, C1825020xU1.class.getName());
            l2(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindDataActual(Effect effect, int i) {
        Effect data = effect;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRStickerViewHolder, bindDataActual, effect_id=");
        sb.append(data.getEffectId());
        sb.append(", name=");
        sb.append(data.getName());
        sb.append(", position=");
        sb.append(i);
        C1814570xDA.LIZJ("XQ_ACCESSIBILITY", StringBuilderCache.release(sb));
        this.a.setText(data.getName());
        C1369740ldh.LIZJ(this.a, (String) CollectionsKt___CollectionsKt.firstOrNull((List) data.getIconUrl().getUrlList()));
        this.itemView.setContentDescription(data.getName());
    }

    @Override // X.C0RWV
    public final void k2(CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1354370lEu.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.a.LJIJJLI();
                Disposable disposable = this.f;
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            }
            this.a.LJIJJLI();
            Disposable disposable2 = this.f;
            if (disposable2 == null) {
                return;
            }
            disposable2.dispose();
            return;
        }
        Disposable disposable3 = this.f;
        if (disposable3 != null && !disposable3.isDisposed()) {
            return;
        }
        this.f = Observable.interval(0L, 100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS509S0200000_36((CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kf__res_0x7f0a4712), this, 1), 11));
    }

    public static void l2(C1825020xU1 c1825020xU1, View view) {
        int adapterPosition;
        String labels;
        c1825020xU1.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Effect data = c1825020xU1.getData();
        if (data != null && -1 != (adapterPosition = c1825020xU1.getAdapterPosition())) {
            C1825030xU2 c1825030xU2 = XrStickerFilterByLabelsSetting.LIZ;
            Effect data2 = c1825020xU1.getData();
            if (data2 != null) {
                labels = data2.getLabels();
            } else {
                labels = null;
            }
            if (XrStickerFilterByLabelsSetting.LIZJ(labels)) {
                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb7e, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            } else {
                c1825020xU1.c.requestSelectSticker(new C709000Rkl<>(data, adapterPosition, c1825020xU1.getCategoryPosition(), false, false, false, null, null, null, null, 984));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1825020xU1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.pa.v.XRStickerViewHolder", "com_bytedance_android_xr_business_effect_panel_view_XRStickerViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0RWV, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final /* bridge */ /* synthetic */ void bindStateActual(Effect effect, CommonDataState commonDataState, Integer num) {
        bindStateActual(effect, commonDataState, num);
    }

    @Override // X.C0RWV
    /* renamed from: h2 */
    public final void bindStateActual(Effect data, CommonDataState state, Integer num) throws Resources.NotFoundException {
        String effectId;
        float f;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRStickerViewHolder, bindStateActual, effect_id=");
        sb.append(data.getEffectId());
        sb.append(", name=");
        sb.append(data.getName());
        sb.append(", position=");
        sb.append(getPosition());
        sb.append(", progress=");
        sb.append(num);
        sb.append(", state=");
        sb.append(state);
        C1814570xDA.LIZJ("XQ_ACCESSIBILITY", StringBuilderCache.release(sb));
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
        TextView textView = this.a.getTextView();
        C0RWY c0rwy = this.e;
        if (c0rwy != null && c0rwy.LIZ(this.b.getCurrentEffect(), data)) {
            i2(true);
            this.g = true;
            if (textView instanceof MarqueeTextView) {
                ((MarqueeTextView) textView).setMarqueeEnable(true);
            }
        } else {
            i2(false);
            this.g = false;
            if (textView instanceof MarqueeTextView) {
                ((MarqueeTextView) textView).setMarqueeEnable(false);
            }
        }
        if (XrStickerFilterByLabelsSetting.LIZ()) {
            boolean zLIZJ = XrStickerFilterByLabelsSetting.LIZJ(data.getLabels());
            View view = this.itemView;
            if (zLIZJ) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
            BaseStickerViewHolder.enableItemTouchScale$default(this, !zLIZJ, 0.0f, 2, null);
        }
        boolean z = this.g;
        String name = data.getName();
        StringBuilder sb2 = new StringBuilder();
        Context context = this.itemView.getContext();
        if (z) {
            sb2.append(context.getResources().getString(R.string.__res_0x7f11b9e6));
        } else {
            sb2.append(context.getResources().getString(R.string.__res_0x7f11b9e5));
        }
        sb2.append(name);
        sb2.append(context.getResources().getString(R.string.__res_0x7f11b9ea));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[xr_sticker_view] XRStickerViewHolder # updateAccessibilityContent, description=");
        sb3.append((Object) sb2);
        C1814570xDA.LIZJ("XQ_ACCESSIBILITY", StringBuilderCache.release(sb3));
        this.itemView.setContentDescription(sb2.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1825020xU1(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, InterfaceC1825220xUL<Effect> viewModel) {
        super(itemView, stickerImageView, stickerDataManager, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
    }
}
