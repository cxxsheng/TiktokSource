package X;

import com.bytedance.android.live.broadcastgame.AudienceGameWidget;
import com.bytedance.android.live.broadcastgame.opengame.OpenPlatformService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import dagger.internal.Preconditions;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464710o6s implements InterfaceC1464730o6u {
    public final C1464710o6s LIZ = this;
    public InterfaceC343270DRa<InterfaceC1464850o76> LIZIZ;
    public InterfaceC343270DRa<InterfaceC1464890o7A> LIZJ;
    public InterfaceC343270DRa<InterfaceC1464820o73> LIZLLL;
    public InterfaceC343270DRa<InterfaceC1465120o7X> LJ;

    public C1464710o6s(final C1477250oR6 c1477250oR6, final C1477280oR9 c1477280oR9, final C1477290oRA c1477290oRA, final C1477300oRB c1477300oRB) {
        this.LIZIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1464850o76>(c1477250oR6) { // from class: X.0o6r
            public final C1477250oR6 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C1464660o6n c1464660o6n = new C1464660o6n();
                Preconditions.checkNotNullFromProvides(c1464660o6n);
                return c1464660o6n;
            }

            {
                this.LIZ = c1477250oR6;
            }
        });
        this.LIZJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1464890o7A>(c1477280oR9) { // from class: X.0o6t
            public final C1477280oR9 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1464890o7A interfaceC1464890o7A = new InterfaceC1464890o7A() { // from class: X.0o6y
                    public WeakReference<AudienceGameWidget> LIZ;

                    @Override // X.InterfaceC1464890o7A
                    public final AudienceGameWidget getAudienceGameWidget() {
                        AudienceGameWidget audienceGameWidget = new AudienceGameWidget();
                        this.LIZ = new WeakReference<>(audienceGameWidget);
                        return audienceGameWidget;
                    }

                    @Override // X.InterfaceC1464890o7A
                    public final void LIZ() {
                        AudienceGameWidget audienceGameWidget;
                        InterfaceC1464760o6x interfaceC1464760o6x;
                        WeakReference<AudienceGameWidget> weakReference = this.LIZ;
                        if (weakReference != null && (audienceGameWidget = weakReference.get()) != null && (interfaceC1464760o6x = audienceGameWidget.a) != null) {
                            interfaceC1464760o6x.LJIIL();
                        }
                    }

                    @Override // X.InterfaceC1464890o7A
                    public final void LIZIZ() {
                        WeakReference<AudienceGameWidget> weakReference = this.LIZ;
                        if (weakReference != null && weakReference.get() != null) {
                            RxBus.LIZJ().LIZ(new C1859907Ac("from_toolbar"));
                        }
                    }

                    @Override // X.InterfaceC1464890o7A
                    public final String getGameCategory() {
                        AudienceGameWidget audienceGameWidget;
                        InterfaceC1464760o6x interfaceC1464760o6x;
                        String gameCategory;
                        WeakReference<AudienceGameWidget> weakReference = this.LIZ;
                        if (weakReference == null || (audienceGameWidget = weakReference.get()) == null || (interfaceC1464760o6x = audienceGameWidget.a) == null || (gameCategory = interfaceC1464760o6x.getGameCategory()) == null) {
                            return "";
                        }
                        return gameCategory;
                    }

                    @Override // X.InterfaceC1464890o7A
                    public final void onSei(String seiMsg) {
                        AudienceGameWidget audienceGameWidget;
                        InterfaceC1464760o6x interfaceC1464760o6x;
                        Intrinsics.checkNotNullParameter(seiMsg, "seiMsg");
                        WeakReference<AudienceGameWidget> weakReference = this.LIZ;
                        if (weakReference != null && (audienceGameWidget = weakReference.get()) != null && (interfaceC1464760o6x = audienceGameWidget.a) != null) {
                            interfaceC1464760o6x.LJIIJJI(seiMsg);
                        }
                    }

                    @Override // X.InterfaceC1464890o7A
                    public final void stopRunningPlugin(String reason) {
                        AudienceGameWidget audienceGameWidget;
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        WeakReference<AudienceGameWidget> weakReference = this.LIZ;
                        if (weakReference != null && (audienceGameWidget = weakReference.get()) != null) {
                            InterfaceC1464760o6x interfaceC1464760o6x = audienceGameWidget.a;
                            if (interfaceC1464760o6x != null) {
                                interfaceC1464760o6x.LIZIZ(reason);
                            }
                            C1465660o8P.LIZIZ.LJ(reason);
                        }
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1464890o7A);
                return interfaceC1464890o7A;
            }

            {
                this.LIZ = c1477280oR9;
            }
        });
        this.LIZLLL = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1464820o73>(c1477290oRA) { // from class: X.0o67
            public final C1477290oRA LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                OpenPlatformService openPlatformService = new OpenPlatformService();
                Preconditions.checkNotNullFromProvides(openPlatformService);
                return openPlatformService;
            }

            {
                this.LIZ = c1477290oRA;
            }
        });
        this.LJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1465120o7X>(c1477300oRB) { // from class: X.0o6v
            public final C1477300oRB LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                return null;
            }

            {
                this.LIZ = c1477300oRB;
            }
        });
    }
}
