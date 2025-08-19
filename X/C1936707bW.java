package X;

import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.07bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1936707bW extends C1937707bg implements Observer<KVData> {
    public final IExternalButton b;
    public View c;
    public DataCenter d;
    public Disposable e;
    public final C1937007bZ f;

    public final void LIZIZ() {
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view = null;
        }
        if (view instanceof ViewGroup) {
            this.b.onViewWillDetach();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07bc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onViewDetached();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.07bZ] */
    public C1936707bW(IExternalButton ext) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.b = ext;
        this.f = new InterfaceC1940407c7() { // from class: X.07bZ
            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                return ToolbarButton.COMMERCE;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                return new AbstractC1938307bm() { // from class: X.07be
                };
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ecom-cart schedule ");
                sb.append(j);
                ALogger.i("AnimationCenterScheduler", StringBuilderCache.release(sb));
                return this.LIZ.b.onTriggerAnimation(j);
            }
        };
    }

    public final boolean LIZJ(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() != 1 || !(viewGroup.getChildAt(0).getTag() instanceof String) || !Intrinsics.areEqual("skin_animation_view", viewGroup.getChildAt(0).getTag())) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        DataCenter dataCenter = null;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -414927467) {
                if (iHashCode == 1579247770 && key.equals("cmd_commerce_ad_show")) {
                    Object data = kVData.getData(Boolean.FALSE);
                    Boolean bool = Boolean.TRUE;
                    LJ(!Intrinsics.areEqual(data, bool));
                    if (Intrinsics.areEqual(data, bool)) {
                        ALogger.e("NewToolbarLog", "onChanged Error:live_ad is true");
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("data_audience_interact_game") || new SSettingKey<Boolean>() { // from class: X.07bd
                {
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return;
            }
            if (kVData.getData() == null) {
                C1673506aA.LJFF().LJ(ToolbarButton.GAME_GUESS.extended());
            }
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            } else {
                dataCenter = dataCenter2;
            }
            Boolean bool2 = (Boolean) dataCenter.get("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", (String) Boolean.FALSE);
            if (bool2 == null) {
                return;
            }
            boolean zBooleanValue = bool2.booleanValue();
            if (!zBooleanValue) {
                ALogger.e("NewToolbarLog", "onChanged Error:DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH is false");
            }
            LJ(zBooleanValue);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r10 != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1936707bW.LJ(boolean):void");
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        dataCenter.removeObserver(this);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            ALogger.i("AnimationCenterScheduler", "unregister ecom-cart");
            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
            if (iAnimationSchedulerLIZ != null) {
                iAnimationSchedulerLIZ.F11(this.f);
            }
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c = view;
        this.d = dataCenter;
        this.b.onLoad();
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (!dataCenter.has("cmd_commerce_ad_show")) {
            LJ(true);
        } else {
            ALogger.e("NewToolbarLog", "onLoad Error:live_ad is true");
        }
        dataCenter.observe("cmd_commerce_ad_show", this, true);
        if (C06QY.LIZ.getValue().booleanValue()) {
            dataCenter.observe("data_audience_interact_game", this);
        }
        if (!C1617020s4X.LIZ.getValue().LIZLLL()) {
            LIZLLL(view, room);
        }
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            ALogger.i("AnimationCenterScheduler", "register ecom-cart");
            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
            if (iAnimationSchedulerLIZ != null) {
                iAnimationSchedulerLIZ.Yj(this.f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, com.bytedance.android.live.core.widget.HSImageView] */
    public final void LIZLLL(View view, Room room) {
        T t2;
        if (SkinHelper.shouldChangeSkin(room, 5)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            View view2 = this.c;
            View view3 = null;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view2 = null;
            }
            if (view2 instanceof ViewGroup) {
                View view4 = this.c;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view4 = null;
                }
                ViewGroup viewGroup = (ViewGroup) view4;
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        if ((viewGroup.getChildAt(i) instanceof HSImageView) && (viewGroup.getChildAt(i).getTag() instanceof String) && Intrinsics.areEqual("skin_animation_view", viewGroup.getChildAt(i).getTag())) {
                            View childAt = viewGroup.getChildAt(i);
                            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.live.core.widget.HSImageView");
                            t2 = childAt;
                            break;
                        }
                        i++;
                    } else {
                        t2 = 0;
                        break;
                    }
                }
                objectRef.element = t2;
            }
            if (objectRef.element == 0) {
                objectRef.element = new HSImageView(view.getContext());
                View view5 = this.c;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view5 = null;
                }
                if (view5 instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(C1621630sBy.LJI(), 66.0f), (int) UIUtils.dip2Px(C1621630sBy.LJI(), 66.0f));
                    layoutParams.gravity = 17;
                    View view6 = this.c;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    } else {
                        view3 = view6;
                    }
                    ((ViewGroup) view3).addView((View) objectRef.element, layoutParams);
                }
                ((View) objectRef.element).setTag("skin_animation_view");
                SkinHelper.setIcon(5, room, (HSImageView) objectRef.element, new ALambdaS528S0200000_3(objectRef, (Ref.ObjectRef<HSImageView>) this, (C1936707bW) 32));
            }
            C04U8 c04u8 = new SSettingKey<Long>() { // from class: X.04U8
            };
            if (c04u8.getValue().longValue() > 0) {
                Disposable disposable = this.e;
                if (disposable != null) {
                    disposable.dispose();
                }
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                Long value = c04u8.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                long jLongValue = value.longValue();
                Long value2 = c04u8.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                long jLongValue2 = value2.longValue();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                observableCompat.getClass();
                this.e = ObservableCompat.LIZ(jLongValue, jLongValue2, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(objectRef, (Ref.ObjectRef<HSImageView>) this, (C1936707bW) 115), 545));
            }
        }
    }
}
