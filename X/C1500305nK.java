package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1500305nK extends C1500505nM {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1500305nK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void bind(Aweme aweme) {
        String str;
        UrlModel urlModel;
        String nickname;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new C05ZK(this));
        if (aweme == null) {
            return;
        }
        View view = this.c;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            ViewExtensionsKt.makeGone(appCompatTextView);
        }
        AppCompatImageView appCompatImageView = this.f;
        if (appCompatImageView != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = this.f;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(R.drawable.__res_0x7f082d1f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("合集 · ");
        MixStruct mixInfo = aweme.getMixInfo();
        UrlModel avatarThumb = null;
        if (mixInfo != null) {
            str = mixInfo.mixName;
        } else {
            str = null;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        AppCompatTextView appCompatTextView2 = this.e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(strRelease);
        }
        AppCompatTextView appCompatTextView3 = this.h;
        if (appCompatTextView3 != null) {
            User author = aweme.getAuthor();
            if (author == null || (nickname = author.getNickname()) == null) {
                nickname = "";
            }
            appCompatTextView3.setText(nickname);
        }
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        List listLJIIZILJ = OfflineActiveDownloadManager.LJIIZILJ();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJIIZILJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((Aweme) next).getMixId(), aweme.getMixId())) {
                arrayList.add(next);
            }
        }
        AppCompatTextView appCompatTextView4 = this.d;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setText(String.valueOf(arrayList.size()));
        }
        Iterator it2 = arrayList.iterator();
        long jLJIILIIL = 0;
        while (it2.hasNext()) {
            Aweme aweme2 = (Aweme) it2.next();
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            jLJIILIIL += OfflineActiveDownloadManager.LJIILIIL(aweme2);
        }
        AppCompatTextView appCompatTextView5 = this.k;
        if (appCompatTextView5 != null) {
            appCompatTextView5.setText(C1500005nH.LIZ(jLJIILIIL));
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            smartImageView.setCircleOptions(builderNewBuilder.build());
        }
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null) {
            MixStruct mixInfo2 = aweme.getMixInfo();
            if (mixInfo2 != null) {
                urlModel = mixInfo2.cover;
            } else {
                urlModel = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.into(smartImageView2);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            lightenImageRequestBuilderLoad.display();
        }
        SmartAvatarBorderView smartAvatarBorderView = this.g;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f0600f2);
            smartAvatarBorderView.setBorderWidth(1);
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                avatarThumb = author2.getAvatarThumb();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(avatarThumb));
            lightenImageRequestBuilderLoad2.into(smartAvatarBorderView);
            lightenImageRequestBuilderLoad2.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            lightenImageRequestBuilderLoad2.display();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS4S0300000_2(this, arrayList, aweme, 79));
        AppCompatTextView appCompatTextView6 = this.j;
        if (appCompatTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView6, new ACListenerS40S0100000_2(this, 2050));
        }
    }
}
