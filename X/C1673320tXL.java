package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.ab.FlowPageOpenOpt4AB;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosDetailCommentEarlyRequestExperiment;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt2AB;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity;
import com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.VideoStatusService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0tXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673320tXL {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58, types: [T, X.0HNn] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, android.content.Context, java.lang.Object] */
    @JvmStatic
    public static void LIZ(SlidesStartContext startContext) {
        int size;
        int i;
        String aid;
        String aid2;
        int i2;
        List<ImageUrlStruct> list;
        String aid3;
        Intrinsics.checkNotNullParameter(startContext, "startContext");
        C0WV3 c0wv3 = null;
        if (((Boolean) PhotosDetailCommentEarlyRequestExperiment.LIZ.getValue()).booleanValue()) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Aweme aweme = startContext.LIZIZ;
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            commentServiceLLLL.LJJIJIIJI(null, new C1048080dGt(aweme, aid3, startContext.LIZLLL.LIZ(), startContext.LIZLLL.LIZ(), false, null, null, null, true, null, FlowPageOpenOpt4AB.LIZ.getCommentCnt(), true, 0, 4848));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ?? context = startContext.LIZ;
        Aweme aweme2 = startContext.LIZIZ;
        if (aweme2 != null && (list = aweme2.images) != null) {
            size = list.size();
        } else {
            size = 1;
        }
        final String eventType = startContext.LIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = context;
        PhotosFlowPageOpenOpt3AB.Config config = PhotosFlowPageOpenOpt3AB.LIZ;
        if (config.getNitaPreloadInflateOpt()) {
            objectRef.element = new ContextWrapper(objectRef) { // from class: X.0HNn
                public Resources LIZ;

                @Override // android.content.ContextWrapper, android.content.Context
                public final Resources getResources() {
                    if (this.LIZ == null) {
                        this.LIZ = super.getResources();
                    }
                    Resources resources = this.LIZ;
                    Intrinsics.checkNotNull(resources);
                    return resources;
                }

                {
                    super(objectRef.element);
                }
            };
        }
        if (config.getNitaPreloadInflateOpt()) {
            C1688480tvn.LIZIZ((Context) objectRef.element, "flow_page_normal_nita_view_v3", new C1BF8(eventType) { // from class: X.0tXM
                public final String a;

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "flow_page_normal_nita_view_v3";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    ArrayList arrayList = new ArrayList();
                    PhotosFlowPageOpenOpt3AB.Config config2 = PhotosFlowPageOpenOpt3AB.LIZ;
                    if (PhotosFlowPageOpenOpt3AB.LIZ(this.a)) {
                        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d27e0));
                    }
                    arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d27f0));
                    return CollectionsKt___CollectionsKt.toIntArray(arrayList);
                }

                {
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    this.a = eventType;
                }
            }, 1);
            C1688480tvn.LIZIZ((Context) objectRef.element, "flow_page_nita_view_constraint", new C1BF8() { // from class: X.0tXO
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d27ee};
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "flow_page_nita_view_constraint";
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final ViewGroup parent(Context context2) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    return new ConstraintLayout(context2);
                }
            }, 1);
        }
        PhotosFlowPageOpenOpt2AB.Config config2 = PhotosFlowPageOpenOpt2AB.LIZ;
        if (config2.getNitaPreloadInflateOpt()) {
            C1688480tvn.LIZIZ((Context) objectRef.element, "flow_page_normal_nita_view_v2", new C1BF8() { // from class: X.0tXR
                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "flow_page_normal_nita_view_v2";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d27f2, R.layout.__res_0x7f0d27f1, R.layout.__res_0x7f0d27ef};
                }
            }, 1);
        }
        if (config.getNitaPreloadInflateOpt()) {
            C1688480tvn.LIZIZ((Context) objectRef.element, "flow_page_nita_view_constraint2", new C1BF8() { // from class: X.0tXN
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d27f4};
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "flow_page_nita_view_constraint2";
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final ViewGroup parent(Context context2) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    return new ConstraintLayout(context2);
                }
            }, 1);
        }
        C1688480tvn.LIZIZ((Context) objectRef.element, "flow_page_normal_nita_view_v1", new C1BF8() { // from class: X.0tXQ
            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d27e7};
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "flow_page_normal_nita_view_v1";
            }
        }, 1);
        if (config2.getNitaPreloadInflateOpt()) {
            if (C1659960tBn.LIZIZ) {
                i2 = C1659960tBn.LIZ;
            } else {
                i2 = 1;
            }
            i = i2 + 1;
        } else {
            i = 1;
        }
        C1688480tvn.LIZIZ((Context) objectRef.element, "flow_page_photo_item_nita_view", new C1BF8() { // from class: X.0tXP
            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d3537};
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "flow_page_photo_item_nita_view";
            }
        }, RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(i, size), 1));
        ISlidesSharePlayerManager iSlidesSharePlayerManagerLIZJ = C1079290e5E.LIZIZ.LIZJ();
        String playerKey = iSlidesSharePlayerManagerLIZJ.LJJLIIIJILLIZJL(startContext.LIZ, startContext.LIZIZ, startContext.LIZJ);
        iSlidesSharePlayerManagerLIZJ.LJJLIIIJLLLLLLLZ(playerKey, startContext.LJFF);
        IPlayerManager iPlayerManager = startContext.LJI;
        if (iPlayerManager != null) {
            iSlidesSharePlayerManagerLIZJ.LJJLIIIIJ(playerKey, startContext.LIZIZ, iPlayerManager, startContext.LJII);
            C1664720tJT.LIZ = true;
            VideoStatusService.INSTANCE.interceptVideoPause("photos_flow_page", startContext.LIZJ);
        } else {
            iSlidesSharePlayerManagerLIZJ.LJJLJ(startContext.LIZIZ, playerKey);
        }
        SlidesDetailParamsProxy.Builder builder = startContext.LIZLLL;
        if (playerKey != null) {
            Bundle bundle = builder.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putString(SlidesDetailParamsProxy.intentKeys[2], playerKey);
        } else {
            builder.getClass();
        }
        SlidesDetailParamsProxy.Builder builder2 = startContext.LIZLLL;
        String str = startContext.LIZJ;
        if (str != null) {
            Bundle bundle2 = builder2.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle2.putString(SlidesDetailParamsProxy.intentKeys[0], str);
        } else {
            builder2.getClass();
        }
        Aweme aweme3 = startContext.LIZIZ;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        builder2.LIZLLL(aid);
        Intent intent = new Intent((Context) context, (Class<?>) FlowPageActivity.class);
        intent.putExtras(startContext.LIZLLL.LIZ);
        final View view = startContext.LJIIIZ;
        if (view != null) {
            startContext.LJIIJ = ActivityOptionsCompat.LIZJ(view, 0, 0, view.getWidth(), view.getHeight()).toBundle();
            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
            Aweme aweme4 = startContext.LIZIZ;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            if (C143300Zw.LIZ) {
                c0wv3 = new C0WV3(view) { // from class: X.0WV4
                    public Rect LIZIZ;

                    @Override // X.C0WV3, X.C1BHR
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.C0WV3, X.C1BHR
                    public final Rect LJ() {
                        return this.LIZIZ;
                    }

                    @Override // X.C0WV3, X.C1BHR
                    public final void LJI() {
                        this.LIZIZ = super.LJ();
                    }

                    @Override // X.C0WV3, X.C1BHR
                    public final Bitmap LJFF() {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.LIZ.getWidth(), this.LIZ.getHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        this.LIZ.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNullParameter(view, "view");
                        this.LIZIZ = super.LJ();
                    }
                };
            }
            SlidesStaggerScaleAnimStore.LIZLLL(aid2, view, false, false, c0wv3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, startContext.LJIIJ);
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        PhotosFlowMonitor.g.put(playerKey, Long.valueOf(SystemClock.elapsedRealtime()));
        PhotosFlowMonitor.h.put(playerKey, Long.valueOf(jElapsedRealtime));
    }
}
