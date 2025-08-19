package X;

import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.HomeSideBarAbilityComponent;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS27S2000000_20;

/* renamed from: X.0XRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC853100XRx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HomeSideBarAbilityComponent a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public RunnableC853100XRx(HomeSideBarAbilityComponent homeSideBarAbilityComponent, String str, String str2) {
        this.a = homeSideBarAbilityComponent;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HomeSideBarAbilityComponent homeSideBarAbilityComponent = this.a;
        String str = this.b;
        String str2 = this.c;
        homeSideBarAbilityComponent.h = null;
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(str, new ALambdaS27S2000000_20(str, str2, 0));
    }
}
