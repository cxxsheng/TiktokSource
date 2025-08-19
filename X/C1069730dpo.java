package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.exp.LVTheaterTabLargeFontExp;
import com.ss.android.ugc.aweme.favorites.model.CompassInfo;
import com.ss.ugc.aweme.PayInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069730dpo extends RecyclerView.ViewHolder implements InterfaceC1031100cpV {
    public static final /* synthetic */ int l = 0;
    public final Bundle a;
    public final Function2<String, View, Unit> b;
    public final RemoteImageView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxButton g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final ProgressBar j;
    public CompassInfo k;

    public final void h2() {
        int i;
        CompassInfo compassInfo = this.k;
        if (compassInfo == null) {
            return;
        }
        if (compassInfo.getAlbumType() == 2) {
            i = 0;
        } else {
            i = 1;
        }
        String str = "";
        if (!TextUtils.equals(compassInfo.getAlbumItemId(), "")) {
            Function2<String, View, Unit> function2 = this.b;
            if (function2 != null) {
                String aid = compassInfo.getAid();
                if (aid != null) {
                    str = aid;
                }
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                function2.invoke(str, itemView);
                return;
            }
            return;
        }
        Context context = this.itemView.getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//long_video_media?album_id=");
        sb.append(compassInfo.getAlbumId());
        sb.append("&eid=&seq=");
        sb.append(i);
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
    }

    @Override // X.InterfaceC1031100cpV
    public final void Q1() {
        String albumItemId;
        String string;
        String imprId;
        String albumItemId2;
        String albumId;
        PayInfo payInfo;
        LogPbBean logPb;
        CompassInfo compassInfo = this.k;
        Integer numValueOf = null;
        if (compassInfo != null) {
            albumItemId = compassInfo.getAlbumItemId();
        } else {
            albumItemId = null;
        }
        if (!TextUtils.equals(albumItemId, "")) {
            CompassInfo compassInfo2 = this.k;
            if (compassInfo2 != null && compassInfo2.getHasSendMob()) {
                return;
            }
            CompassInfo compassInfo3 = this.k;
            if (compassInfo3 != null) {
                compassInfo3.setHasSendMob(true);
            }
            Bundle bundle = this.a;
            if (bundle != null) {
                string = bundle.getString("previous_page", "");
            } else {
                string = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            CompassInfo compassInfo4 = this.k;
            if (compassInfo4 != null && (logPb = compassInfo4.getLogPb()) != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", imprId);
            eventMapBuilderNewBuilder.appendParam("previous_page", string);
            eventMapBuilderNewBuilder.appendParam("enter_from", "collection_video");
            CompassInfo compassInfo5 = this.k;
            if (compassInfo5 != null) {
                albumItemId2 = compassInfo5.getAlbumItemId();
            } else {
                albumItemId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", albumItemId2);
            eventMapBuilderNewBuilder.appendParam("group_source", 24);
            CompassInfo compassInfo6 = this.k;
            if (compassInfo6 != null) {
                albumId = compassInfo6.getAlbumId();
            } else {
                albumId = null;
            }
            eventMapBuilderNewBuilder.appendParam("album_id", albumId);
            CompassInfo compassInfo7 = this.k;
            if (compassInfo7 != null && (payInfo = compassInfo7.getPayInfo()) != null) {
                numValueOf = Integer.valueOf(payInfo.payType);
            }
            eventMapBuilderNewBuilder.appendParam("payment_type", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_lv_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolderV2", "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolderV2", "mobLongVideoShow", "()V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c8  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.widget.TextView, com.bytedance.dux.text.DuxTextView] */
    @Override // X.InterfaceC1031100cpV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0(com.ss.android.ugc.aweme.favorites.model.CompassInfo r14) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1069730dpo.B0(com.ss.android.ugc.aweme.favorites.model.CompassInfo):void");
    }

    public final void i2(DuxTextView duxTextView, float f) {
        if (LVTheaterTabLargeFontExp.LIZ()) {
            if (duxTextView != null) {
                duxTextView.setTextSize(2, f);
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setTextSize(0, C1621630sBy.LIZJ(f));
        }
    }

    public C1069730dpo(View view, Bundle bundle, Function2 function2) {
        super(view);
        this.a = bundle;
        this.b = function2;
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_j_res_0x7f0a7e9a);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkx);
        this.g = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.skm);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s6i);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2fl_res_0x7f0ab8ea);
        this.j = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_item_progress);
    }
}
