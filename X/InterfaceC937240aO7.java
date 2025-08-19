package X;

import android.content.Context;
import com.ss.android.ugc.aweme.base.common.CallResult;
import com.ss.android.ugc.aweme.base.common.ServiceImpl;
import kotlin.jvm.functions.Function1;

@ServiceImpl("com.ss.android.ugc.aweme.live.livehostimpl.LiveSDKProxyHostImpl")
/* renamed from: X.0aO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC937240aO7 extends AnonymousClass0698 {
    <T extends InterfaceC925640a5P, R> CallResult<R> downLoadLivePlugin(Context context, T t2, Function1<? super T, ? extends R> function1);

    boolean hasPluginInstalled();

    boolean initLive(String str);

    void initMidLayerIfNeed();

    boolean isLiveLegoTaskOpt();
}
