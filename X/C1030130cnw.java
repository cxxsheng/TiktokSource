package X;

import Y.ACListenerS1S0400000_2;
import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.commerce.service.models.PromotionToutiao;
import com.ss.android.ugc.aweme.commerce.service.models.SeckillInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030130cnw extends PagerAdapter {
    public final ArrayList<View> a;
    public Function2<? super DetailPromotion, ? super Integer, Unit> b;
    public final Lazy c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        if (this.a.size() == 1) {
            return 1.0f;
        }
        return 0.8862069f;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.addView(this.a.get(i));
        View view = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, this.a.get(i));
    }

    public C1030130cnw(Context context, String enterFrom, List promotions) {
        boolean z;
        View viewInflate;
        long skuMinPrice;
        SeckillInfo secKillInfo;
        Object objCreateFailure;
        C01Y9 c01y9;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(237));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Iterator it = promotions.iterator();
        while (it.hasNext()) {
            DetailPromotion detailPromotion = (DetailPromotion) it.next();
            if (ABManager.getInstance().getBooleanValue(true, "feed_product_card_new_ui", 31744, false)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d0764, (ViewGroup) null);
            } else {
                viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d0763, (ViewGroup) null);
            }
            RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uqz);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq_);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qii);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uqy);
            final DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f7v);
            final DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq__res_0x7f0a883a);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qoi);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq0);
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq1);
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq4);
            List<UrlModel> listLJFF = C1030140cnx.LJFF(detailPromotion);
            if (listLJFF != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.getOrNull(listLJFF, 0)) != null) {
                FrescoHelper.LJIIJJI(urlModel, remoteImageView);
            }
            textView.setText(C1030140cnx.LJI(detailPromotion));
            if (C1030140cnx.LJ(detailPromotion)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                textView3.setText(C1030330coG.LIZJ(detailPromotion.getMinPrice()));
            } else if (detailPromotion.getToutiao() != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                if (C1030140cnx.LIZ(detailPromotion)) {
                    PromotionToutiao toutiao = detailPromotion.getToutiao();
                    if (toutiao != null && (secKillInfo = toutiao.getSecKillInfo()) != null) {
                        skuMinPrice = secKillInfo.getSkuMinPrice();
                    } else {
                        skuMinPrice = 0;
                    }
                    textView3.setText(C1030330coG.LIZJ(skuMinPrice));
                } else {
                    textView3.setText(C1030330coG.LIZJ(detailPromotion.getMinPrice()));
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            try {
                C1030150cny c1030150cny = (C1030150cny) ((Gson) this.c.getValue()).fromJson(detailPromotion.getAnchorContent(), C1030150cny.class);
                if (c1030150cny != null) {
                    String strLIZJ = c1030150cny.LIZJ();
                    if (strLIZJ != null && strLIZJ.length() != 0) {
                        textView4.setVisibility(0);
                        textView4.setText(c1030150cny.LIZJ());
                    } else {
                        textView4.setVisibility(8);
                    }
                    if (ABManager.getInstance().getBooleanValue(true, "enable_ecom_anchor_refactor_ab", 31744, true)) {
                        String strLIZLLL = c1030150cny.LIZLLL();
                        if (strLIZLLL != null && strLIZLLL.length() != 0) {
                            textView5.setVisibility(0);
                            textView5.setText(c1030150cny.LIZLLL());
                        } else {
                            textView5.setVisibility(8);
                        }
                    }
                    List<C01Y9> listLIZ = c1030150cny.LIZ();
                    String strLIZ = (listLIZ == null || (c01y9 = (C01Y9) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) == null || (strLIZ = c01y9.LIZ()) == null) ? "" : strLIZ;
                    boolean zLIZ = C1027390cjW.LIZ(strLIZ);
                    boolean zLIZ2 = C1027390cjW.LIZ(c1030150cny.LIZIZ());
                    if (!zLIZ && !zLIZ2) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        if (zLIZ) {
                            if (!zLIZ2) {
                                textView2.setVisibility(0);
                                textView2.setText(strLIZ);
                                duxImageView.setVisibility(8);
                                duxTextView.setVisibility(8);
                                objCreateFailure = Unit.INSTANCE;
                            } else {
                                textView2.setVisibility(0);
                                textView2.setText(strLIZ);
                                duxTextView.setText(c1030150cny.LIZIZ());
                                duxTextView.setVisibility(4);
                                objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.047G
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Layout layout;
                                        DuxTextView duxTextView2 = duxTextView;
                                        if (duxTextView2 != null && (layout = duxTextView2.getLayout()) != null) {
                                            DuxImageView duxImageView2 = duxImageView;
                                            DuxTextView duxTextView3 = duxTextView;
                                            int lineCount = layout.getLineCount();
                                            if (lineCount > 0) {
                                                if (layout.getEllipsisCount(lineCount - 1) > 0) {
                                                    duxImageView2.setVisibility(8);
                                                    duxTextView3.setVisibility(8);
                                                } else {
                                                    duxImageView2.setVisibility(0);
                                                    duxTextView3.setVisibility(0);
                                                }
                                            }
                                        }
                                    }
                                }));
                            }
                        } else {
                            textView2.setVisibility(8);
                            duxImageView.setVisibility(8);
                            duxTextView.setVisibility(0);
                            duxTextView.setText(c1030150cny.LIZIZ());
                            objCreateFailure = Unit.INSTANCE;
                        }
                    }
                } else {
                    textView4.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.car.ecm35", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                textView4.setVisibility(8);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECMultiProCardVPAdapter"), "ECMultiProCardVPAdapter cardContent fromJson error", null, 2, null);
            }
            Intrinsics.checkNotNull(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS1S0400000_2(viewInflate, detailPromotion, promotions, this, 10));
            this.a.add(viewInflate);
        }
    }
}
