package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292580BSb extends C0BSX implements Observer<KVData> {
    public static final /* synthetic */ int n = 0;
    public LinkInviteListWidget f;
    public WidgetManager g;
    public DataCenter h;
    public final TransmitHandler j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1397m;

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/LinkInviteContainerFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LinkInviteContainerFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    public C292580BSb() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LinkInviteContainerFragment_<init>_handler");
        this.j = transmitHandler;
        this.k = -1;
    }

    @Override // X.C0BW2
    public final float vV() {
        float fLJIIJJI = UtilityKotlinExtentionsKt.LJIIJJI(C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f);
        SimpleDateFormat simpleDateFormat = LinkPanelUtilKt.LIZ;
        return fLJIIJJI - 48;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        DataCenter dataCenter = this.h;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            WidgetManager widgetManager = this.g;
            if (widgetManager != null) {
                widgetManager.unload(this.f);
            }
            WidgetManager widgetManager2 = this.g;
            if (widgetManager2 != null) {
                widgetManager2.contentView = null;
            }
            this.g = null;
            this.f = null;
            this.c = null;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LinkInviteListWidget linkInviteListWidget;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -821254260 && key.equals("data_audio_talk_show_invite_list_or_search") && (linkInviteListWidget = this.f) != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                this.g = WidgetManager.of((FragmentActivity) context, getView());
                WidgetManager widgetManager = this.g;
                if (widgetManager != null) {
                    widgetManager.load(R.id.l68, linkInviteListWidget);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        LinkInviteListWidget linkInviteListWidget;
        BannerWidget bannerWidget;
        super.setUserVisibleHint(z);
        LinkInviteListWidget linkInviteListWidget2 = this.f;
        if (linkInviteListWidget2 != null && linkInviteListWidget2.isViewValid() && (linkInviteListWidget = this.f) != null) {
            linkInviteListWidget.f5909m = linkInviteListWidget.f5909m;
            RecyclerView recyclerView = linkInviteListWidget.e;
            if (recyclerView != null) {
                recyclerView.setNestedScrollingEnabled(z);
            }
            RecyclerView recyclerView2 = linkInviteListWidget.e;
            if (recyclerView2 != null) {
                recyclerView2.requestLayout();
            }
            if (z && (bannerWidget = linkInviteListWidget.D) != null) {
                bannerWidget.Ig();
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0BUS c0bus = this.c;
        if (c0bus == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fragment", "LinkPanelInviteContainerFragment");
            C0CB7.LJLJJL("talk_room_invite_dialog_is_null", linkedHashMap);
            return;
        }
        DataCenter dataCenter = this.h;
        int i = this.k;
        String str = this.l;
        LinkInviteListWidget linkInviteListWidget = new LinkInviteListWidget();
        linkInviteListWidget.a = c0bus;
        linkInviteListWidget.I = dataCenter;
        linkInviteListWidget.f5907J = i;
        linkInviteListWidget.C = true;
        linkInviteListWidget.p = str;
        this.f = linkInviteListWidget;
        linkInviteListWidget.q = this.f1397m;
        linkInviteListWidget.th();
        DataCenter dataCenter2 = this.h;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_audio_talk_show_invite_list_or_search", this);
        }
        DataCenter dataCenter3 = this.h;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_audio_talk_show_invite_list_or_search", Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39c7, viewGroup, false);
    }
}
