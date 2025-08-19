package X;

import Y.ACListenerS33S0200000_20;
import Y.ASListenerS11S0100000_20;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dislike.demension.DislikePanelAdapter;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.shareim.layout.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.DislikeStructOpt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0WrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840520WrP implements InterfaceC840450WrI {
    public final C2054307uU LIZ;
    public final int LIZIZ;

    public C840520WrP(FeedDislikeDuxBasicPanel panel, C2054307uU c2054307uU) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = c2054307uU;
        this.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC840450WrI
    public final void LIZLLL(Context context, FeedDislikePanelView panelView, List itemList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
    }

    @Override // X.InterfaceC840450WrI
    public final View LIZIZ(Aweme aweme, Context context, FeedDislikePanelView panelView) {
        UrlModel originCover;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        String str = null;
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0847, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1lv_res_0x7f0ab39c);
        C840500WrN c840500WrN = C840470WrK.LIZ;
        textView.setText(C840470WrK.LIZ.LIZLLL());
        Video video = aweme.getVideo();
        if (video != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.04G7
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f85)).setImageBitmap(bitmap);
                        View view = viewInflate;
                        Intrinsics.checkNotNull(view);
                        ViewExtensionsKt.LJIIIIZZ(view);
                    }
                }
            });
        } else {
            EnsureManager.ensureNotReachHere("DISLIKE_PANEL_V3_COVER_ERROR");
            Intrinsics.checkNotNull(viewInflate);
            ViewExtensionsKt.makeGone(viewInflate);
        }
        panelView.showDividers(false);
        return viewInflate;
    }

    @Override // X.InterfaceC840450WrI
    public final void LIZ(Context context, FeedDislikePanelView panelView, FeedDislikeDuxBasicPanel dislikeDuxBasicPanel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        Intrinsics.checkNotNullParameter(dislikeDuxBasicPanel, "dislikeDuxBasicPanel");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(panelView, R.id.tmc).setVisibility(8);
        final C1052703xK c1052703xK = new C1052703xK(context, null);
        ((TextView) c1052703xK.D1(R.id.cqo)).setText("取消");
        ((AppCompatTextView) c1052703xK.D1(R.id.cqo)).setBackgroundResource(R.drawable.__res_0x7f081395);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1052703xK.D1(R.id.cqo), R.id.cqo)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1052703xK.D1(R.id.cqo), new ACListenerS33S0200000_20(dislikeDuxBasicPanel, context, 35));
        ViewGroup.LayoutParams layoutParams = c1052703xK.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        }
        marginLayoutParams.setMargins(DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1052703xK, marginLayoutParams);
        panelView.addView(c1052703xK, 1);
        List<DislikeEntityStructOpt> list = C679420Qe9.LIZ;
        C679420Qe9.LIZLLL = new InterfaceC679410Qe8() { // from class: X.0R3Z
            @Override // X.InterfaceC679410Qe8
            public final void LIZ() {
                int size;
                String str;
                List<DislikeEntityStructOpt> list2 = C679420Qe9.LIZ;
                if (((ArrayList) list2).size() == 0 && ((str = C679420Qe9.LIZJ) == null || str.length() == 0)) {
                    ((TextView) c1052703xK.D1(R.id.cqo)).setText("取消");
                    ((AppCompatTextView) c1052703xK.D1(R.id.cqo)).setBackgroundResource(R.drawable.__res_0x7f081395);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1052703xK.D1(R.id.cqo), R.id.cqo);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    return;
                }
                String str2 = C679420Qe9.LIZJ;
                if (str2 != null && str2.length() != 0) {
                    size = ((ArrayList) list2).size() + 1;
                } else {
                    size = ((ArrayList) list2).size();
                }
                TextView textView = (TextView) c1052703xK.D1(R.id.cqo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("提交(");
                sb.append(size);
                sb.append(')');
                textView.setText(StringBuilderCache.release(sb));
                ((AppCompatTextView) c1052703xK.D1(R.id.cqo)).setBackgroundResource(R.drawable.__res_0x7f081396);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1052703xK.D1(R.id.cqo), R.id.cqo);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.aweme.dislike.demension.DislikePanelAdapter] */
    @Override // X.InterfaceC840450WrI
    public final View LIZJ(Context context, String eventType, FeedDislikePanelView panelView, List<DislikeStructOpt> list) {
        MaxHeightRecyclerView maxHeightRecyclerView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0848, (ViewGroup) null);
        objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f86);
        objectRef2.element = new DislikePanelAdapter(list, eventType, this.LIZ);
        if (C840470WrK.LIZ.LIZJ().length() > 0 && (maxHeightRecyclerView = (MaxHeightRecyclerView) objectRef.element) != null) {
            maxHeightRecyclerView.setMaxHeight(((int) (ScreenUtil.INSTANCE.getScreenHeight() * 0.73d)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 286, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        RecyclerView recyclerView = (RecyclerView) objectRef.element;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) objectRef2.element);
        }
        RecyclerView recyclerView2 = (RecyclerView) objectRef.element;
        if (recyclerView2 != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 2, 1, false);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0BBr
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    DislikePanelAdapter dislikePanelAdapter = objectRef2.element;
                    Intrinsics.checkNotNull(dislikePanelAdapter);
                    int itemViewType = dislikePanelAdapter.getItemViewType(i);
                    if (itemViewType == 0 || itemViewType != 1) {
                        return 2;
                    }
                    return 1;
                }
            });
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerView3 = (RecyclerView) objectRef.element;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS11S0100000_20(panelView, 6));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
        Activity activityLIZ = IMExtensionsKt.LIZ(context);
        InterfaceC840870Wry interfaceC840870Wry = new InterfaceC840870Wry() { // from class: X.0WrQ
            @Override // X.InterfaceC840870Wry
            public final void LIZ(int i) {
                if (i > this.LIZ.LIZIZ) {
                    MaxHeightRecyclerView maxHeightRecyclerView2 = objectRef.element;
                    if (maxHeightRecyclerView2 != null) {
                        maxHeightRecyclerView2.setMaxHeight(0);
                    }
                    final View view = viewInflate;
                    final Ref.ObjectRef<MaxHeightRecyclerView> objectRef3 = objectRef;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WrR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MaxHeightRecyclerView maxHeightRecyclerView3 = objectRef3.element;
                            if (maxHeightRecyclerView3 != null) {
                                C1044620dBJ.LJJJLL(maxHeightRecyclerView3, view.getHeight());
                            }
                        }
                    });
                    return;
                }
                if (C840470WrK.LIZ.LIZJ().length() > 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView3 = objectRef.element;
                    if (maxHeightRecyclerView3 != null) {
                        maxHeightRecyclerView3.setMaxHeight(((int) (ScreenUtil.INSTANCE.getScreenHeight() * 0.73d)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 286, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                } else {
                    MaxHeightRecyclerView maxHeightRecyclerView4 = objectRef.element;
                    if (maxHeightRecyclerView4 != null) {
                        maxHeightRecyclerView4.setMaxHeight(640);
                    }
                }
                MaxHeightRecyclerView maxHeightRecyclerView5 = objectRef.element;
                if (maxHeightRecyclerView5 == null) {
                    return;
                }
                maxHeightRecyclerView5.requestLayout();
            }
        };
        keyboardUtil.getClass();
        if (activityLIZ != null) {
            KeyboardUtil.LIZJ(activityLIZ.getWindow(), interfaceC840870Wry);
        }
        return viewInflate;
    }
}
