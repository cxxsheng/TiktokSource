package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.feed.video.product.ECTagLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.04Bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1099704Bs extends PagerAdapter {
    public final ArrayList<View> a;
    public Function2<? super C1029800cnP, ? super Integer, Unit> b;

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
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.addView(this.a.get(i));
        View view = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0cnO, android.view.View, java.lang.Object] */
    public C1099704Bs(List<C1029800cnP> promotionList, final Context context) {
        Intrinsics.checkNotNullParameter(promotionList, "promotionList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        for (C1029800cnP c1029800cnP : promotionList) {
            ?? r2 = new FrameLayout(context) { // from class: X.0cnO
                public final SimpleDraweeView a;
                public final DuxTextView b;
                public final ECTagLayout c;
                public final DuxTextView d;
                public final DuxTextView e;
                public final DuxTextView f;
                public final DuxTextView g;
                public final DuxTextView h;

                @Override // android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vi.pro14.ECVideoInnerProductCardView", "com_ss_android_ugc_aweme_commerce_sdk_feed_video_product_ECVideoInnerProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    FrameLayout.inflate(context, R.layout.__res_0x7f0d076f, this);
                    this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wz__res_0x7f0a963e);
                    this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w8y);
                    this.c = (ECTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ois);
                    this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3lx_res_0x7f0ac03c);
                    this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3l1_res_0x7f0ac040);
                    this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_l_res_0x7f0ab7d1);
                    this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2z__res_0x7f0abc30);
                    this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._27p_res_0x7f0abd5d);
                }

                private final void setPrice(C1029800cnP c1029800cnP2) {
                    long jLIZ;
                    String strLIZIZ;
                    C1029830cnS c1029830cnSLIZIZ = c1029800cnP2.LIZIZ();
                    if (c1029830cnSLIZIZ != null) {
                        jLIZ = c1029830cnSLIZIZ.LIZ();
                    } else {
                        jLIZ = 0;
                    }
                    String strRelease = "";
                    if (c1029830cnSLIZIZ == null || (strLIZIZ = c1029830cnSLIZIZ.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    long j = 100;
                    String strValueOf = String.valueOf(jLIZ / j);
                    long j2 = jLIZ % j;
                    if (j2 != 0) {
                        if (j2 < 10) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(".0");
                            sb.append(j2);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            long j3 = 10;
                            if (j2 % j3 == 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append('.');
                                sb2.append(j2 / j3);
                                strRelease = StringBuilderCache.release(sb2);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append('.');
                                sb3.append(j2);
                                strRelease = StringBuilderCache.release(sb3);
                            }
                        }
                    }
                    DuxTextView duxTextView = this.d;
                    if (duxTextView != null) {
                        duxTextView.setText("¥");
                    }
                    DuxTextView duxTextView2 = this.e;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(strValueOf);
                    }
                    DuxTextView duxTextView3 = this.f;
                    if (duxTextView3 != null) {
                        duxTextView3.setText(strRelease);
                    }
                    DuxTextView duxTextView4 = this.g;
                    if (duxTextView4 != null) {
                        duxTextView4.setText(strLIZIZ);
                    }
                }

                public final void LIZ(C1029800cnP product) {
                    String strLIZ;
                    boolean z;
                    String uri;
                    int iIntValue;
                    int iIntValue2;
                    Integer height;
                    Integer width;
                    Intrinsics.checkNotNullParameter(product, "product");
                    SimpleDraweeView simpleDraweeView = this.a;
                    if (simpleDraweeView != null) {
                        IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(C1894460zI1.LIZ);
                        ECUrlModel eCUrlModel = new ECUrlModel();
                        UrlModel urlModelLIZ = product.LIZ();
                        List<String> urlList = null;
                        if (urlModelLIZ != null) {
                            uri = urlModelLIZ.getUri();
                        } else {
                            uri = null;
                        }
                        eCUrlModel.setUri(uri);
                        UrlModel urlModelLIZ2 = product.LIZ();
                        if (urlModelLIZ2 != null) {
                            urlList = urlModelLIZ2.getUrlList();
                        }
                        eCUrlModel.setUrlList(urlList);
                        UrlModel urlModelLIZ3 = product.LIZ();
                        if (urlModelLIZ3 != null && (width = urlModelLIZ3.getWidth()) != null) {
                            iIntValue = width.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        eCUrlModel.setWidth(iIntValue);
                        UrlModel urlModelLIZ4 = product.LIZ();
                        if (urlModelLIZ4 != null && (height = urlModelLIZ4.getHeight()) != null) {
                            iIntValue2 = height.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        eCUrlModel.setHeight(iIntValue2);
                        iECHostFrescoServiceLIZ.bindImage(simpleDraweeView, eCUrlModel);
                    }
                    DuxTextView duxTextView = this.b;
                    if (duxTextView != null) {
                        duxTextView.setText(product.LJI());
                    }
                    ECTagLayout eCTagLayout = this.c;
                    String str = "";
                    if (eCTagLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCTagLayout);
                        C1029820cnR c1029820cnRLIZLLL = product.LIZLLL();
                        if (c1029820cnRLIZLLL == null || (strLIZ = c1029820cnRLIZLLL.LIZ()) == null) {
                            strLIZ = "";
                        }
                        if (strLIZ.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            Context context2 = eCTagLayout.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            DuxTextView duxTextView2 = new DuxTextView(context2, null, 0);
                            duxTextView2.setText(strLIZ);
                            duxTextView2.setGravity(17);
                            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(eCTagLayout.getContext(), R.color.__res_0x7f060888));
                            duxTextView2.setPadding(C047S.LIZ(6), 0, C047S.LIZ(6), 0);
                            duxTextView2.setTextSize(1, 10.0f);
                            duxTextView2.setBackgroundResource(R.drawable.__res_0x7f081117);
                            eCTagLayout.addView(duxTextView2, new LinearLayout.LayoutParams(-2, C047S.LIZ(16)));
                        } else {
                            List<C1029810cnQ> listLJFF = product.LJFF();
                            if (listLJFF != null) {
                                int i = 0;
                                for (C1029810cnQ c1029810cnQ : listLJFF) {
                                    if (i < 4) {
                                        String strLIZ2 = c1029810cnQ.LIZ();
                                        if (strLIZ2 == null) {
                                            strLIZ2 = "";
                                        }
                                        if (strLIZ2.length() > 0) {
                                            Context context3 = eCTagLayout.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                            C1068103zo c1068103zo = new C1068103zo(context3);
                                            String strLIZIZ = c1029810cnQ.LIZIZ();
                                            if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                                                DuxImageView duxImageView = c1068103zo.b;
                                                if (duxImageView != null) {
                                                    duxImageView.setVisibility(0);
                                                }
                                                DuxTextView duxTextView3 = c1068103zo.a;
                                                if (duxTextView3 != null) {
                                                    duxTextView3.setVisibility(0);
                                                }
                                                DuxTextView duxTextView4 = c1068103zo.a;
                                                if (duxTextView4 != null) {
                                                    duxTextView4.setText(strLIZIZ);
                                                }
                                            } else {
                                                DuxImageView duxImageView2 = c1068103zo.b;
                                                if (duxImageView2 != null) {
                                                    duxImageView2.setVisibility(8);
                                                }
                                                DuxTextView duxTextView5 = c1068103zo.a;
                                                if (duxTextView5 != null) {
                                                    duxTextView5.setVisibility(8);
                                                }
                                            }
                                            DuxTextView duxTextView6 = c1068103zo.c;
                                            if (duxTextView6 != null) {
                                                duxTextView6.setText(strLIZ2);
                                            }
                                            if (i > 0) {
                                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                                                layoutParams.setMargins(C047S.LIZ(4), 0, 0, 0);
                                                eCTagLayout.addView(c1068103zo, layoutParams);
                                            } else {
                                                eCTagLayout.addView(c1068103zo);
                                            }
                                            i++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    setPrice(product);
                    DuxTextView duxTextView7 = this.h;
                    if (duxTextView7 != null) {
                        String strLJ = product.LJ();
                        if (strLJ != null) {
                            str = strLJ;
                        }
                        duxTextView7.setText(str);
                    }
                }
            };
            r2.LIZ(c1029800cnP);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, new ACListenerS4S0300000_2(this, c1029800cnP, promotionList, 63));
            this.a.add(r2);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, this.a.get(i));
    }
}
