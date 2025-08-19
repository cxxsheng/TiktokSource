package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0CcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321720CcZ extends FrameLayout {
    public final int a;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FeaturedShowView", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FeaturedShowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321720CcZ(Context context) {
        int screen_width;
        int iLIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (SharedUtils.Companion.getSCREEN_WIDTH() - C357840Dtj.LIZIZ(32)) / 2;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ccb, this, true).setBackgroundColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061982));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.icu), Integer.valueOf(R.id.icw), Integer.valueOf(R.id.icv), Integer.valueOf(R.id.ict)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, ((Number) it.next()).intValue()));
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next;
            Intrinsics.checkNotNull(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = this.a;
            layoutParams.width = i3;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            i3 = 0;
                        } else {
                            i3 = (i3 * 74) / 171;
                        }
                    } else {
                        screen_width = SharedUtils.Companion.getSCREEN_WIDTH() - this.a;
                        iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4);
                    }
                } else {
                    screen_width = SharedUtils.Companion.getSCREEN_WIDTH() - ((this.a * 74) / 171);
                    iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4);
                }
                i3 = screen_width - iLIZ;
            }
            layoutParams.height = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            i = i2;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    public final void LIZ(C0CWS c0cws, InterfaceC321340Cbx interfaceC321340Cbx, boolean z) {
        TextWithOneIconElement textWithOneIconElementLIZLLL;
        C0CWT c0cwt;
        String str;
        C0CWT c0cwt2;
        List<ImageModel> listLIZJ;
        ImageModel imageModel;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.ict), Integer.valueOf(R.id.icu), Integer.valueOf(R.id.icw), Integer.valueOf(R.id.icv)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, ((Number) it.next()).intValue()));
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GenericDraweeView genericDraweeView = (GenericDraweeView) next;
            if (c0cws != null && (c0cwt2 = c0cws.LIZ) != null && (listLIZJ = c0cwt2.LIZJ()) != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.getOrNull(listLIZJ, i)) != null) {
                ECFrescoHelper.bindImage(genericDraweeView, imageModel.getRemote());
            }
            i = i2;
        }
        TextWithOneIconElementView textWithOneIconElementView = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icx);
        if (z) {
            Intrinsics.checkNotNull(textWithOneIconElementView);
            textWithOneIconElementView.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(textWithOneIconElementView);
            textWithOneIconElementView.setVisibility(0);
            if (c0cws != null && (c0cwt = c0cws.LIZ) != null) {
                textWithOneIconElementLIZLLL = c0cwt.LIZLLL();
            } else {
                textWithOneIconElementLIZLLL = null;
            }
            TextWithOneIconElementView.LIZ(textWithOneIconElementView, textWithOneIconElementLIZLLL, null, false, null, 14);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textWithOneIconElementView, new ACListenerS40S0100000_2(interfaceC321340Cbx, 863));
        }
        if (c0cws == null || (str = c0cws.LIZIZ) == null) {
            str = "图片，商品评论";
        }
        setContentDescription(str);
        if (z) {
            setBackgroundColor(-1);
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Cdy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SimpleDraweeView simpleDraweeView = new SimpleDraweeView(this.a.getContext());
                    this.a.addView(simpleDraweeView, -1, -1);
                    this.a.buildDrawingCache();
                    simpleDraweeView.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.a.getDrawingCache()));
                }
            }, 300L);
        }
    }
}
