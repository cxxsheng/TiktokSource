package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.blur.RealtimeBlurView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323450CfM extends SlcRoundFrameLayout {
    public final AnchorV4VM c;
    public C1054803xf d;
    public List<? extends ECUrlModel> e;

    public final void LIZIZ() {
        final List<ECUrlModel> listLJIIJJI;
        RecyclerView.Adapter adapter;
        InterfaceC330420Cqb interfaceC330420CqbMl1;
        if (this.e != null) {
            return;
        }
        AnchorV4VM anchorV4VM = this.c;
        if (anchorV4VM != null && (interfaceC330420CqbMl1 = anchorV4VM.ml1()) != null) {
            listLJIIJJI = interfaceC330420CqbMl1.LJIIJJI();
        } else {
            listLJIIJJI = null;
        }
        this.e = listLJIIJJI;
        if (listLJIIJJI != null) {
            C1054803xf c1054803xf = this.d;
            if (c1054803xf != null) {
                final Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1054803xf.setAdapter(new RecyclerView.Adapter<C323440CfL>(context, listLJIIJJI) { // from class: X.0CfK
                    public final List<ECUrlModel> a;
                    public final int b;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.a.size();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(context, "ctx");
                        Intrinsics.checkNotNullParameter(listLJIIJJI, "picData");
                        this.a = listLJIIJJI;
                        this.b = ScreenUtils.getScreenWidth2(context);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Context context2 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        View viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d34d8, parent, false);
                        C323440CfL c323440CfL = new C323440CfL(viewInflate);
                        c323440CfL.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryz);
                        c323440CfL.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryy);
                        c323440CfL.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryx);
                        return c323440CfL;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        boolean z;
                        ECUrlModel eCUrlModel;
                        C323440CfL holder = (C323440CfL) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if (CollectionsKt___CollectionsKt.getOrNull(this.a, i) != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            SimpleDraweeView simpleDraweeView = holder.b;
                            if (simpleDraweeView != null) {
                                simpleDraweeView.setVisibility(8);
                            }
                            View view = holder.c;
                            if (view != null) {
                                view.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        SimpleDraweeView simpleDraweeView2 = holder.b;
                        List<ECUrlModel> list = this.a;
                        if (list != null) {
                            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
                        } else {
                            eCUrlModel = null;
                        }
                        ECFrescoHelper.bindImage(simpleDraweeView2, eCUrlModel);
                        SimpleDraweeView simpleDraweeView3 = holder.b;
                        if (simpleDraweeView3 != null) {
                            simpleDraweeView3.setVisibility(0);
                        }
                        View view2 = holder.c;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        if (!holder.d) {
                            View view3 = holder.a;
                            if (view3 != null) {
                                view3.scrollBy(0, ((int) (this.b * 0.6f)) - C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4));
                            }
                            holder.d = true;
                        }
                        SimpleDraweeView simpleDraweeView4 = holder.b;
                        if (simpleDraweeView4 == null) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = simpleDraweeView4.getLayoutParams();
                        int i2 = (int) (this.b * 1.6f);
                        layoutParams.width = i2;
                        layoutParams.height = i2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView4, layoutParams);
                    }
                });
            }
            C1054803xf c1054803xf2 = this.d;
            if (c1054803xf2 != null && (adapter = c1054803xf2.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.topnavbg.PdpNavBGLayerView", "com_bytedance_android_shopping_slice_elements_topnavbg_PdpNavBGLayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323450CfM(Context context, AnchorV4VM anchorV4VM) {
        List<InterfaceC328350CnG> list;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = anchorV4VM;
        if (!C323230Cf0.LIZIZ()) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1054803xf c1054803xf = new C1054803xf(context2);
            c1054803xf.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            addView(c1054803xf, -1, -1);
            this.d = c1054803xf;
            RealtimeBlurView realtimeBlurView = new RealtimeBlurView(getContext(), null);
            realtimeBlurView.setOverlayColor(0);
            realtimeBlurView.setBlurRadius(C357840Dtj.LIZ(40));
            addView(realtimeBlurView, -1, -1);
            View view = new View(getContext());
            view.setAlpha(0.4f);
            view.setBackgroundColor(-1);
            addView(view, -1, -1);
            if (anchorV4VM != null && (list = anchorV4VM.H1) != null) {
                ((ArrayList) list).add(new InterfaceC328350CnG() { // from class: X.0CfN
                    @Override // X.InterfaceC328350CnG
                    public final void j3(int i, Bitmap bitmap) {
                    }

                    @Override // X.InterfaceC328350CnG
                    public final void k3(boolean z) {
                    }

                    @Override // X.InterfaceC328350CnG
                    public final void l3(int i) {
                    }

                    @Override // X.InterfaceC328350CnG
                    public final void i3() {
                        this.LIZ.LIZIZ();
                    }

                    @Override // X.InterfaceC328350CnG
                    public final void h3(int i, Bitmap bitmap) {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    }

                    @Override // X.InterfaceC328350CnG
                    public final void m3(boolean z, boolean z2, Integer num, Integer num2) {
                        LinearLayoutManager linearLayoutManager;
                        int iIntValue;
                        C1054803xf c1054803xf2 = this.LIZ.d;
                        RecyclerView.LayoutManager layoutManager = null;
                        if (c1054803xf2 != null) {
                            layoutManager = c1054803xf2.getLayoutManager();
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            int iIntValue2 = 0;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            }
                            linearLayoutManager.scrollToPositionWithOffset(iIntValue, iIntValue2);
                        }
                    }
                });
            }
            LIZIZ();
        }
    }
}
