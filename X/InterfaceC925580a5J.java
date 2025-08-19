package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.base.common.ServiceImpl;
import java.util.HashMap;
import java.util.Map;

@ServiceImpl("com.bytedance.livesdk.LivePlatformHostService")
/* renamed from: X.0a5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC925580a5J extends AnonymousClass0698 {
    void addAdParamsInBundle(Bundle bundle, VHPreviewContext vHPreviewContext);

    IPreviewMessageManager createPreviewMessageManager(Context context, long j, Map<String, String> map);

    View createWidgetNitaView(Context context, VHWidget vHWidget);

    C0UPZ fetchPlayerOptAB();

    boolean fetchPreloadAB();

    C916290ZqK fetchVHEventOptAB();

    IComponentsAlign getComponentsAlign(AnonymousClass0690 anonymousClass0690);

    int getDesiredTopSpaceHeight();

    <T> T getRetrofitApi(Class<T> cls);

    AnonymousClass0699 getViewHolderHostAb();

    boolean isWidgetInPreloadList(Class<?> cls);

    void pakeageMessageCreate(HashMap<String, String> map, VHPreviewContext vHPreviewContext);

    void sendAdEvent(String str, String str2, String str3, String str4, String str5, Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    void sendEvent(String str, Map<String, String> map);
}
