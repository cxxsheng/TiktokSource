package X;

import O.O;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS41S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07VW, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07VW extends C07VV {
    public boolean A;
    public final String k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1261m;
    public TextView n;
    public TextView o;
    public ViewGroup p;
    public TextView q;
    public TextView r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f1262t;
    public SmartImageView u;
    public TextView v;
    public SmartImageView w;
    public GridLayout x;
    public TextView y;
    public SmartImageView z;

    @Override // X.C07VV, X.C07PL
    public final void bo0() {
        this.A = false;
    }

    @Override // X.C07VV
    public final Integer LIZ() {
        return Integer.valueOf(R.layout.__res_0x7f0d4015);
    }

    public final C07V6 LJIIJ() {
        InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(this.a).Pg(PaidSceneEnum.PAID_ROOM);
        if (interfaceC1910407TnPg != null) {
            return (C07V6) interfaceC1910407TnPg.getAbility(C07V6.class);
        }
        return null;
    }

    public List<String> LJIILIIL() {
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        PaidLiveData paidLiveDataLIZJ = LIZJ();
        if (paidLiveDataLIZJ != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveDataLIZJ.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
            return ticketSession.tags;
        }
        return null;
    }

    public String LJIILJJIL() {
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        PaidLiveData paidLiveDataLIZJ = LIZJ();
        if (paidLiveDataLIZJ != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveDataLIZJ.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
            return ticketSession.title;
        }
        return null;
    }

    public List<String> LJIIIZ() {
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        IImageModel iImageModel;
        PaidLiveData paidLiveDataLIZJ = LIZJ();
        if (paidLiveDataLIZJ != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveDataLIZJ.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null && (iImageModel = ticketSession.cover) != null) {
            return iImageModel.getUrls();
        }
        return null;
    }

    public TicketData.PaidLivePriceInfoV2 LJIIJJI() {
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        Map<Long, TicketData.PaidLivePriceInfoV2> map;
        PaidLiveData paidLiveDataLIZJ = LIZJ();
        if (paidLiveDataLIZJ != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveDataLIZJ.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null && (map = ticketSession.priceMap) != null) {
            return map.get(1L);
        }
        return null;
    }

    @Override // X.C07VV, X.C07PL
    public final void logTempMaskShow() {
        InterfaceC1910507To interfaceC1910507ToLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start log temp mask show, hasLogMaskShow=");
        sb.append(this.A);
        sb.append(", paidSceneEntry=");
        sb.append(this.a.getPaidSceneViewEntry());
        ALogger.d(this.k, StringBuilderCache.release(sb));
        if (this.A && this.a.getPaidSceneViewEntry() == PaidSceneViewEntry.FEED_PREVIEW) {
            return;
        }
        C07V6 c07v6LJIIJ = LJIIJ();
        if (c07v6LJIIJ != null) {
            c07v6LJIIJ.logTempMaskShow();
        }
        this.a.getSceneContext().el1().setValue(Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("try log temp mask show for feed preview, tealog ability=");
        sb2.append(C1915807Vp.LJI(this.a));
        ALogger.d(this.k, StringBuilderCache.release(sb2));
        View view = getView();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if ((!(context instanceof Activity) || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus((Activity) context)) && view.getVisibility() == 0 && view.getGlobalVisibleRect(new Rect()) && (interfaceC1910507ToLJI = C1915807Vp.LJI(this.a)) != null) {
            interfaceC1910507ToLJI.Pk1();
            this.A = true;
        }
    }

    @Override // X.C07VV
    public final void LJII() throws Throwable {
        HSImageView hSImageView;
        HSImageView hSImageView2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        ViewGroup viewGroup;
        TextView textView5;
        TextView textView6;
        ViewGroup viewGroup2;
        TextView textView7;
        SmartImageView smartImageView;
        TextView textView8;
        SmartImageView smartImageView2;
        GridLayout gridLayout;
        TextView textView9;
        super.LJII();
        ViewGroup viewGroup3 = this.c;
        SmartImageView smartImageView3 = null;
        if (viewGroup3 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.b1r);
        } else {
            hSImageView = null;
        }
        this.f = hSImageView;
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b1p);
        } else {
            hSImageView2 = null;
        }
        this.g = hSImageView2;
        ViewGroup viewGroup5 = this.c;
        if (viewGroup5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.uev);
        } else {
            textView = null;
        }
        this.l = textView;
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.qgn);
        } else {
            textView2 = null;
        }
        this.f1261m = textView2;
        ViewGroup viewGroup7 = this.c;
        if (viewGroup7 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.sqn);
        } else {
            textView3 = null;
        }
        this.n = textView3;
        ViewGroup viewGroup8 = this.c;
        if (viewGroup8 != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id._8__res_0x7f0a05d7);
        } else {
            textView4 = null;
        }
        this.o = textView4;
        ViewGroup viewGroup9 = this.c;
        if (viewGroup9 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.kd__res_0x7f0a46c2);
        } else {
            viewGroup = null;
        }
        this.p = viewGroup;
        ViewGroup viewGroup10 = this.c;
        if (viewGroup10 != null) {
            textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.hor);
        } else {
            textView5 = null;
        }
        this.q = textView5;
        ViewGroup viewGroup11 = this.c;
        if (viewGroup11 != null) {
            textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.hob);
        } else {
            textView6 = null;
        }
        this.r = textView6;
        ViewGroup viewGroup12 = this.c;
        if (viewGroup12 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id._0ib_res_0x7f0aacb7);
        } else {
            viewGroup2 = null;
        }
        this.s = viewGroup2;
        ViewGroup viewGroup13 = this.c;
        if (viewGroup13 != null) {
            textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.osw);
        } else {
            textView7 = null;
        }
        this.f1262t = textView7;
        ViewGroup viewGroup14 = this.c;
        if (viewGroup14 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id.avatar);
        } else {
            smartImageView = null;
        }
        this.u = smartImageView;
        ViewGroup viewGroup15 = this.c;
        if (viewGroup15 != null) {
            textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id._0in_res_0x7f0aacc3);
        } else {
            textView8 = null;
        }
        this.v = textView8;
        ViewGroup viewGroup16 = this.c;
        if (viewGroup16 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup16, R.id.n_z_res_0x7f0a5f46);
        } else {
            smartImageView2 = null;
        }
        this.w = smartImageView2;
        ViewGroup viewGroup17 = this.c;
        if (viewGroup17 != null) {
            gridLayout = (GridLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup17, R.id.r5__res_0x7f0a77b1);
        } else {
            gridLayout = null;
        }
        this.x = gridLayout;
        ViewGroup viewGroup18 = this.c;
        if (viewGroup18 != null) {
            textView9 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup18, R.id.s5y);
        } else {
            textView9 = null;
        }
        this.y = textView9;
        ViewGroup viewGroup19 = this.c;
        if (viewGroup19 != null) {
            smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup19, R.id.s6h);
        }
        this.z = smartImageView3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07VW(IPaidSceneScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubScribeRoomPreviewMaskView[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getSceneEnum());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.k = StringBuilderCache.release(sb);
    }

    @Override // X.C07PL
    public final void aL0(IRenderView iRenderView, boolean z) {
        boolean z2;
        C07V6 c07v6LJIIJ;
        GridLayout gridLayout;
        User owner;
        String strC;
        IImageModel iImageModelLIZIZ;
        TextPaint paint;
        String str;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        ViewGroup viewGroup;
        if (this.i) {
            ViewGroup viewGroup2 = this.c;
            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                viewGroup.setVisibility(0);
            }
            ALogger.d(this.k, "render has rendered, skip");
            return;
        }
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", "paidlive_window_tryend");
        LJIIIIZZ();
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS16S0200000_2(this, bundle, 149));
        }
        ViewGroup viewGroup5 = this.s;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS41S0100000_3(this, 230));
        }
        TextView textView = this.l;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f1261m;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.q;
        if (textView3 != null) {
            textView3.setText(this.b.LJ);
        }
        SettingKey<Boolean> settingKey = VSSettingKeys.LIVE_PAID_WEAKEN_ENABLE;
        Boolean value = settingKey.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && this.a.getSceneEnum().getPaidLiveTypeInt() != PaidSceneEnum.SUBSCRIBE_ROOM.getPaidLiveTypeInt()) {
            TextView textView4 = this.r;
            if (textView4 != null) {
                textView4.setText("解锁后可观看整场直播");
            }
        } else {
            TextView textView5 = this.r;
            if (textView5 != null) {
                textView5.setText(this.b.LJFF);
            }
        }
        TicketData.PaidLivePriceInfoV2 paidLivePriceInfoV2LJIIJJI = LJIIJJI();
        if (paidLivePriceInfoV2LJIIJJI != null) {
            if (paidLivePriceInfoV2LJIIJJI.unitPosition == 1) {
                TextView textView6 = this.o;
                if (textView6 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView6);
                }
                TextView textView7 = this.l;
                if (textView7 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView7);
                }
                TextView textView8 = this.l;
                if (textView8 != null) {
                    textView8.setText(paidLivePriceInfoV2LJIIJJI.currency);
                }
                TextView textView9 = this.f1261m;
                if (textView9 != null) {
                    textView9.setText(paidLivePriceInfoV2LJIIJJI.amount);
                }
            } else {
                TextView textView10 = this.o;
                if (textView10 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView10);
                }
                TextView textView11 = this.l;
                if (textView11 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView11);
                }
                TextView textView12 = this.o;
                if (textView12 != null) {
                    textView12.setText(paidLivePriceInfoV2LJIIJJI.currency);
                }
                TextView textView13 = this.f1261m;
                if (textView13 != null) {
                    textView13.setText(paidLivePriceInfoV2LJIIJJI.amount);
                }
            }
        }
        C07W3 c07w3LJFF = LJFF();
        if (c07w3LJFF != null && c07w3LJFF.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = "";
        if (z2) {
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_GRAP_BUTTON_SHOW, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
            SmartImageView smartImageView = this.z;
            if (smartImageView != null) {
                UtilityKotlinExtentionsKt.LJIL(smartImageView);
            }
            TextView textView14 = this.f1261m;
            if (textView14 != null) {
                textView14.setText("0");
            }
            TextView textView15 = this.n;
            if (textView15 != null) {
                textView15.setVisibility(0);
            }
            TextView textView16 = this.n;
            if (textView16 != null) {
                PaidLiveData paidLiveDataLIZJ = LIZJ();
                if (paidLiveDataLIZJ == null || (iMainPaidLiveData = (IMainPaidLiveData) paidLiveDataLIZJ.castToOrNull(IMainPaidLiveData.class)) == null || (ticketSession = iMainPaidLiveData.getTicketSession()) == null || (str = ticketSession.price) == null) {
                    str = "";
                }
                textView16.setText("¥".concat(str));
            }
            TextView textView17 = this.n;
            if (textView17 != null && (paint = textView17.getPaint()) != null) {
                paint.setFlags(17);
            }
            C07W3 c07w3LJFF2 = LJFF();
            if (c07w3LJFF2 != null && (iImageModelLIZIZ = c07w3LJFF2.LIZIZ()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(iImageModelLIZIZ.getUrls()));
                lightenImageRequestBuilderLoad.into(this.z);
                lightenImageRequestBuilderLoad.display();
            }
        } else {
            TextView textView18 = this.n;
            if (textView18 != null) {
                textView18.setVisibility(8);
            }
            SmartImageView smartImageView2 = this.z;
            if (smartImageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(smartImageView2);
            }
        }
        if (Intrinsics.areEqual(settingKey.getValue(), bool) && this.a.getSceneEnum().getPaidLiveTypeInt() != PaidSceneEnum.SUBSCRIBE_ROOM.getPaidLiveTypeInt()) {
            TextView textView19 = this.y;
            if (textView19 != null) {
                textView19.setText("解锁继续看");
            }
        } else {
            TextView textView20 = this.y;
            if (textView20 != null) {
                textView20.setText(this.b.LJII);
            }
        }
        TextView textView21 = this.y;
        if (textView21 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(textView21, this.b.LJIIIIZZ);
        }
        TextView textView22 = this.v;
        if (textView22 != null) {
            String strLJIILJJIL = this.b.LIZIZ;
            if (strLJIILJJIL == null) {
                strLJIILJJIL = LJIILJJIL();
            }
            textView22.setText(strLJIILJJIL);
        }
        TextView textView23 = this.f1262t;
        if (textView23 != null) {
            Room roomLIZLLL = LIZLLL();
            if (roomLIZLLL != null && (owner = roomLIZLLL.getOwner()) != null && (strC = O.C("@", owner.getRemarkNameOrRealNickName())) != null) {
                str2 = strC;
            }
            textView23.setText(str2);
        }
        SmartImageView smartImageView3 = this.w;
        if (smartImageView3 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/ic_pay_live.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            smartImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        SmartImageView smartImageView4 = this.u;
        if (smartImageView4 != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(LJIIIZ()));
            lightenImageRequestBuilderLoad2.into(smartImageView4);
            lightenImageRequestBuilderLoad2.display();
        }
        GridLayout gridLayout2 = this.x;
        if (gridLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(gridLayout2);
        }
        List<String> listLJIILIIL = LJIILIIL();
        if (listLJIILIIL != null) {
            for (String str3 : listLJIILIIL) {
                if (str3 != null && LIZIZ() != null && (gridLayout = this.x) != null) {
                    Context contextLIZIZ = LIZIZ();
                    Intrinsics.checkNotNull(contextLIZIZ);
                    C1049103wk c1049103wk = new C1049103wk((FragmentActivity) contextLIZIZ);
                    TextView textView24 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1049103wk, R.id.zy7);
                    if (textView24 != null) {
                        textView24.setText(str3);
                    }
                    gridLayout.addView(c1049103wk);
                }
            }
        }
        ViewGroup viewGroup6 = this.c;
        if ((viewGroup6 == null || viewGroup6.getVisibility() != 0) && this.s != null && this.p != null) {
            ArrayList arrayList = new ArrayList();
            HSImageView hSImageView = this.f;
            if (hSImageView != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hSImageView, "alpha", 0.0f, 0.98f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat);
            }
            HSImageView hSImageView2 = this.g;
            if (hSImageView2 != null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(hSImageView2, "alpha", 0.0f, 0.98f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat2);
            }
            ViewGroup viewGroup7 = this.s;
            if (viewGroup7 != null) {
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup7, "translationY", UtilityKotlinExtentionsKt.LJIIIZ(50), 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat3);
            }
            ViewGroup viewGroup8 = this.s;
            if (viewGroup8 != null) {
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup8, "alpha", 0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat4);
            }
            ViewGroup viewGroup9 = this.p;
            if (viewGroup9 != null) {
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewGroup9, "alpha", 0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat5, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat5);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(300L);
            animatorSet.playTogether(arrayList);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07Vj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    ViewGroup viewGroup10 = this.a.c;
                    if (viewGroup10 != null) {
                        viewGroup10.setVisibility(0);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup10 = this.a.c;
                    if (viewGroup10 != null) {
                        viewGroup10.setVisibility(0);
                    }
                    ViewGroup viewGroup11 = this.a.s;
                    if (viewGroup11 != null) {
                        viewGroup11.setAlpha(1.0f);
                    }
                    ViewGroup viewGroup12 = this.a.p;
                    if (viewGroup12 != null) {
                        viewGroup12.setAlpha(1.0f);
                    }
                    HSImageView hSImageView3 = this.a.g;
                    if (hSImageView3 != null) {
                        hSImageView3.setAlpha(1.0f);
                    }
                    HSImageView hSImageView4 = this.a.f;
                    if (hSImageView4 != null) {
                        hSImageView4.setAlpha(1.0f);
                    }
                }
            });
            animatorSet.start();
        }
        logTempMaskShow();
        if (LJIIJ() != null && ((c07v6LJIIJ = LJIIJ()) == null || c07v6LJIIJ.Zc())) {
            C07V6 c07v6LJIIJ2 = LJIIJ();
            if (c07v6LJIIJ2 != null) {
                c07v6LJIIJ2.q4(this.v);
            }
            ALogger.d(this.k, "do appendAdLabelIfNeed");
        }
        this.i = true;
    }
}
