package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2R, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0B2R extends RecyclerView.ViewHolder {
    public final View a;
    public final C285840B2d b;
    public final RecyclerView c;
    public final C286050B2y d;
    public final HSImageView e;
    public final HSImageView f;
    public Room g;
    public FeedItem h;
    public int i;

    public abstract void h2(int i, FeedItem feedItem);

    public abstract void l2();

    public final void i2() {
        ImageModel imageModel;
        RoomAppearance roomAppearance;
        RoomAppearance roomAppearance2;
        ImageModel imageModel2;
        Room room = this.g;
        ImageModel imageModel3 = null;
        if (room != null) {
            imageModel = room.operationLabel;
        } else {
            imageModel = null;
        }
        if (imageModel != null) {
            UIUtils.setViewVisibility(this.f, 0);
            Room room2 = this.g;
            if (room2 != null) {
                imageModel2 = room2.operationLabel;
            } else {
                imageModel2 = null;
            }
            TransmitHandler transmitHandler = ImageLoader.LIZ;
            C286290B3w c286290B3w = new C286290B3w(imageModel2);
            c286290B3w.LJ = new ImageLoadListenerAdapter() { // from class: X.0B2T
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    HSImageView hSImageView = this.LIZ.f;
                    if (hSImageView != null) {
                        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                        layoutParams.width = (int) (layoutParams.height * (i / i2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
                    }
                }
            };
            c286290B3w.LIZ(this.f);
        } else {
            UIUtils.setViewVisibility(this.f, 8);
        }
        Room room3 = this.g;
        if (room3 != null && room3.appearance != null && room3 != null && (roomAppearance = room3.appearance) != null && roomAppearance.coverDynamicMask != null) {
            HSImageView hSImageView = this.e;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            Room room4 = this.g;
            if (room4 != null && (roomAppearance2 = room4.appearance) != null) {
                imageModel3 = roomAppearance2.coverDynamicMask;
            }
            TransmitHandler transmitHandler2 = ImageLoader.LIZ;
            C286290B3w c286290B3w2 = new C286290B3w(imageModel3);
            c286290B3w2.LJ = new ImageLoadListenerAdapter() { // from class: X.0B2S
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams;
                    float width;
                    HSImageView hSImageView2 = this.LIZ.e;
                    if (hSImageView2 != null) {
                        layoutParams = hSImageView2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    float f = i2 / i;
                    HSImageView hSImageView3 = this.LIZ.e;
                    if (hSImageView3 != null) {
                        width = hSImageView3.getWidth();
                    } else {
                        width = 0.0f;
                    }
                    if (layoutParams != null) {
                        layoutParams.height = (int) (width * f);
                    }
                    HSImageView hSImageView4 = this.LIZ.e;
                    if (hSImageView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView4, layoutParams);
                    }
                }
            };
            c286290B3w2.LJFF = true;
            c286290B3w2.LIZ(this.e);
            return;
        }
        HSImageView hSImageView2 = this.e;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
    }

    public final HashMap<String, String> k2() {
        String enterFromMerge;
        String str;
        C0B36 liveOntologyRecord;
        HashMap<String, String> map = new HashMap<>();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map.put("drawer_page", enterFromMerge);
        Room room = this.g;
        if (room != null && room.isMergeVSRoom()) {
            LiveVSLog.p.getClass();
            map.putAll(C930870aDq.LIZIZ(room).LIZ());
            Activity activityLIZ = C1901330zT6.LIZ(this.itemView.getContext());
            if (activityLIZ != null) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) != 6) {
                    str = "portrait";
                } else {
                    str = "landscape";
                }
                map.put("vs_screen_type", str);
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2() {
        /*
            Method dump skipped, instructions count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2R.j2():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B2R(View rootView, C285840B2d adapter, RecyclerView recyclerView, C286050B2y c286050B2y) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = rootView;
        this.b = adapter;
        this.c = recyclerView;
        this.d = c286050B2y;
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o3q);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o8__res_0x7f0a6552);
    }
}
