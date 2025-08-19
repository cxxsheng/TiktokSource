package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiHeaderImageExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0Z9V, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9V extends BaseModule implements C0ZH4 {
    public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final C0Z9X d;
    public C2142508Ku e;
    public LinearLayout f;
    public C0ZHW g;
    public int[] h;
    public C1068390dne i;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
    }

    public C0Z9V(C0Z9X c0z9x) {
        this.d = c0z9x;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C1190760gz1)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z = next instanceof C1190760gz1;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0ZHW)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0ZHW) {
            obj = next2;
        }
        this.g = (C0ZHW) obj;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (this.e == null) {
            Context context = moduleContext.LIZ;
            C0Z9X c0z9x = this.d;
            if (c0z9x != null && (num = c0z9x.LIZIZ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.color.BGPrimary;
            }
            this.e = new C2142508Ku(context, iIntValue);
            int iLIZIZ = C1220130hkO.LIZIZ(context);
            C2142508Ku c2142508Ku = this.e;
            if (c2142508Ku != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2142508Ku, new ViewGroup.LayoutParams(-1, j + iLIZIZ));
            }
            C2142508Ku c2142508Ku2 = this.e;
            if (c2142508Ku2 != null) {
                c2142508Ku2.setPadding(0, iLIZIZ, 0, 0);
            }
        }
        if (this.f == null) {
            LinearLayout linearLayout = new LinearLayout(moduleContext.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            this.f = linearLayout;
            linearLayout.addView(this.e);
        }
    }

    @Override // X.C0ZH4
    public final boolean LJJIFFI(float f, float f2) {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return false;
        }
        if (this.h == null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout, iArr);
            this.h = iArr;
        }
        int[] iArr2 = this.h;
        if (iArr2 == null) {
            return false;
        }
        int i = iArr2[0];
        int i2 = iArr2[1];
        if (f < i || f > i + linearLayout.getWidth() || f2 < i2 || f2 > i2 + linearLayout.getHeight()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Context context;
        final String imageUrl;
        String aid;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (context2 = c0zhlB0.LIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(new View(context2), new AppBarLayout.LayoutParams(-1, j));
            }
            C0ZHW c0zhw = this.g;
            if (c0zhw != null) {
                c0zhw.I0(linearLayout);
            }
        }
        C0ZHL c0zhlB02 = B0();
        Intrinsics.checkNotNull(c0zhlB02);
        C1068390dne c1068390dneLIZ = C1016103rQ.LIZ(c0zhlB02.LIZJ);
        if (c1068390dneLIZ == null) {
            return;
        }
        this.i = c1068390dneLIZ;
        C2142508Ku c2142508Ku = this.e;
        if (c2142508Ku != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2142508Ku, R.id._0m3_res_0x7f0aad73)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 495));
        }
        C0ZHL c0zhlB03 = B0();
        final Aweme aweme3 = null;
        if (c0zhlB03 != null) {
            context = c0zhlB03.LIZ;
        } else {
            context = null;
        }
        if (C0Z8X.LIZ(context)) {
            imageUrl = ((C0Z9W) SearchAiHeaderImageExp.LIZIZ.getValue()).LIZ();
        } else {
            imageUrl = ((C0Z9W) SearchAiHeaderImageExp.LIZIZ.getValue()).LIZJ();
        }
        if (imageUrl != null && !StringsKt__StringsKt.isBlank(imageUrl)) {
            C0Z9X c0z9x = this.d;
            if (c0z9x != null && (aweme2 = c0z9x.LIZ) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C0Z9X c0z9x2 = this.d;
            if (c0z9x2 != null && (aweme = c0z9x2.LIZ) != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            String strLIZIZ = ((C0Z9W) SearchAiHeaderImageExp.LIZIZ.getValue()).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            final Uri uri = Uri.parse(strLIZIZ).buildUpon().appendQueryParameter("enter_from", "ai_chat_original_page").appendQueryParameter("group_id", aid).appendQueryParameter("author_id", authorUid).build();
            final C2142508Ku c2142508Ku2 = this.e;
            if (c2142508Ku2 != null) {
                C0Z9X c0z9x3 = this.d;
                if (c0z9x3 != null) {
                    aweme3 = c0z9x3.LIZ;
                }
                Intrinsics.checkNotNull(uri);
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                Intrinsics.checkNotNullParameter(uri, "uri");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c2142508Ku2.a);
                final SmartImageView smartImageView = new SmartImageView(c2142508Ku2.getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                layoutParams.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                smartImageView.setAdjustViewBounds(true);
                c2142508Ku2.a.addView(smartImageView);
                TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.08ZG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = c2142508Ku2.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("logoView attached? ");
                        sb.append(smartImageView.isAttachedToWindow());
                        C1200500hEj.LIZIZ(str, StringBuilderCache.release(sb));
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl);
                        lightenImageRequestBuilderLoad.with(c2142508Ku2.getContext());
                        lightenImageRequestBuilderLoad.callerId("ai_search_logo");
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        final SmartImageView smartImageView2 = smartImageView;
                        final Aweme aweme4 = aweme3;
                        final C2142508Ku c2142508Ku3 = c2142508Ku2;
                        final String str2 = imageUrl;
                        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08ZF
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCanceled() {
                                C1181130gjU.LIZIZ(c2142508Ku3.b, "load logo canceled", null);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onProgress(float f) {
                                C1181130gjU.LIZIZ(c2142508Ku3.b, "load logo onProgress", null);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                C1275970jCS.LIZ(bitmap);
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    smartImageView2.setImageBitmap(bitmap);
                                    smartImageView2.requestLayout();
                                } else {
                                    smartImageView2.setActualImageResource(R.drawable.__res_0x7f085343);
                                }
                                Aweme aweme5 = aweme4;
                                if (aweme5 != null) {
                                    C08ZI.LIZJ(aweme5);
                                }
                                c2142508Ku3.setCenterContainerVisible(true);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                smartImageView2.setImageResource(R.drawable.__res_0x7f085343);
                                Aweme aweme5 = aweme4;
                                if (aweme5 != null) {
                                    C08ZI.LIZJ(aweme5);
                                }
                                c2142508Ku3.setCenterContainerVisible(true);
                                String str3 = c2142508Ku3.b;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("load logo failed: ");
                                sb2.append(str2);
                                C1181130gjU.LIZIZ(str3, StringBuilderCache.release(sb2), th);
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS6S0300000_4(c2142508Ku2, uri, aweme3, 74));
                    }
                });
                return;
            }
            return;
        }
        C2142508Ku c2142508Ku3 = this.e;
        if (c2142508Ku3 == null) {
            return;
        }
        c2142508Ku3.setCenterContainerVisible(false);
    }
}
