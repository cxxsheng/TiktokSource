package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0uOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1706290uOW implements DI, InterfaceC1702180uHt {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final int a;
    public final View b;
    public final InjectionAware c;
    public final ReadOnlyProperty d;
    public View e;
    public Message f;
    public boolean g;

    public void LIZJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void LIZLLL(View componentRoot) {
        Intrinsics.checkNotNullParameter(componentRoot, "componentRoot");
    }

    public void LJ() {
    }

    public abstract boolean LJFF(Message message);

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractC1706290uOW.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1702180uHt
    public final void LIZ() {
        if (this.f != null && this.g) {
            LJ();
            this.f = null;
            this.g = false;
        }
    }

    @Override // X.InterfaceC1702180uHt
    public final void LIZIZ(Message msg) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJFF(msg)) {
            if (this.e == null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, this.a);
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                this.e = viewInflate;
                if (viewInflate != null) {
                    LIZLLL(viewInflate);
                }
            }
            if (this.e != null) {
                this.f = msg;
                this.g = true;
                LIZJ(msg);
                return;
            }
            return;
        }
        LIZ();
    }

    public AbstractC1706290uOW(int i, View itemView, InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = i;
        this.b = itemView;
        this.c = injectionAware;
        this.d = injectionAware.LJI(this, AICommonServiceLogic.class, null);
    }
}
