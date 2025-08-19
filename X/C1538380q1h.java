package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538380q1h extends C1538300q1Z {
    public InterfaceC1483720obX LIZ;
    public Function0<Unit> LIZIZ;
    public int LIZJ;
    public final C1538420q1l LIZLLL;
    public final InterfaceC1538670q2A LJ;

    public C1538380q1h() {
        this(null, null, null, 31);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1538380q1h(InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle, String str, int i) {
        InterfaceC1538670q2A interfaceC1538670q2A;
        interfaceC1538840q2R = (i & 1) != 0 ? null : interfaceC1538840q2R;
        bundle = (i & 4) != 0 ? null : bundle;
        super(interfaceC1538840q2R, bundle, (i & 8) != 0 ? null : str);
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZLLL = new C1538420q1l(getUuid());
        if (bundle != null) {
            bundle.putString("annie_uuid_key", getUuid());
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_OPEN_MULTI_WINDOW.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_OPEN_MULTI_WINDOW.value");
        if (boolLIZ.booleanValue()) {
            interfaceC1538670q2A = new InterfaceC1538670q2A(this) { // from class: X.0q1k
                public final C1538380q1h LIZ;
                public int LIZIZ = -1;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC1538670q2A
                public final void LIZIZ(Resources resources) {
                    C1538420q1l c1538420q1l;
                    Intrinsics.checkNotNullParameter(resources, "resources");
                    this.LIZIZ = resources.getConfiguration().screenWidthDp;
                    C1538380q1h c1538380q1h = this.LIZ;
                    if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initScreenSizeAndOrientation, screenWidthDp:");
                        sb.append(this.LIZIZ);
                        sb.append(", screenHeightDp:");
                        sb.append(resources.getConfiguration().screenHeightDp);
                        c1538420q1l.LJ("AdaptMultiWindowHelper", StringBuilderCache.release(sb));
                    }
                }

                @Override // X.InterfaceC1538670q2A
                public final void LIZ(Configuration configuration, PopupHybridParamVoNew popupHybridParamVoNew) {
                    C1538420q1l c1538420q1l;
                    Intrinsics.checkNotNullParameter(popupHybridParamVoNew, "popupHybridParamVoNew");
                    Intrinsics.checkNotNull(configuration);
                    if (configuration.screenWidthDp != this.LIZIZ) {
                        Intrinsics.checkNotNull(configuration);
                        float f = (configuration.screenWidthDp * 1.0f) / this.LIZIZ;
                        int width = (int) (popupHybridParamVoNew.getWidth() * f);
                        C1538380q1h c1538380q1h = this.LIZ;
                        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("adaptDialogSize, oldWidthDp: ");
                            sb.append(popupHybridParamVoNew.getWidth());
                            sb.append(", newWidthDp:");
                            sb.append(width);
                            sb.append(", ratio:");
                            sb.append(f);
                            c1538420q1l.LJ("AdaptMultiWindowHelper", StringBuilderCache.release(sb));
                        }
                        C1538550q1y.LIZLLL(popupHybridParamVoNew, Integer.valueOf(width), "width");
                    }
                }

                @Override // X.InterfaceC1538670q2A
                public final void LIZJ(Configuration configuration, AnnieCard annieCard) {
                    Intrinsics.checkNotNullParameter(annieCard, "annieCard");
                    Intrinsics.checkNotNull(configuration);
                    if (configuration.screenWidthDp != this.LIZIZ && (annieCard.getMCurrentHybridComponent() instanceof BaseHybridComponent)) {
                        Intrinsics.checkNotNull(configuration);
                        int iLIZ = C1539540q3Z.LIZ(configuration.screenWidthDp * 1.0f);
                        int iLIZ2 = C1539540q3Z.LIZ(configuration.screenHeightDp * 1.0f);
                        IHybridComponent mCurrentHybridComponent = annieCard.getMCurrentHybridComponent();
                        Intrinsics.checkNotNull(mCurrentHybridComponent, "null cannot be cast to non-null type com.bytedance.android.annie.card.base.BaseHybridComponent");
                        ((BaseHybridComponent) mCurrentHybridComponent).updateScreenMetrics(iLIZ, iLIZ2);
                        annieCard.requestLayout();
                        C1538420q1l c1538420q1l = annieCard.getMAnnieContext().LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("adaptLynxScreenSize, newScreenWidthDp:");
                        sb.append(configuration.screenWidthDp);
                        sb.append(", newScreenHeightPx:");
                        sb.append(configuration.screenHeightDp);
                        c1538420q1l.LJ("AdaptMultiWindowHelper", StringBuilderCache.release(sb));
                        this.LIZIZ = configuration.screenWidthDp;
                    }
                }
            };
        } else {
            interfaceC1538670q2A = new InterfaceC1538670q2A() { // from class: X.0q1i
                @Override // X.InterfaceC1538670q2A
                public final void LIZ(Configuration configuration, PopupHybridParamVoNew popupHybridParamVoNew) {
                    Intrinsics.checkNotNullParameter(popupHybridParamVoNew, "popupHybridParamVoNew");
                }

                @Override // X.InterfaceC1538670q2A
                public final void LIZIZ(Resources resources) {
                    Intrinsics.checkNotNullParameter(resources, "resources");
                }

                @Override // X.InterfaceC1538670q2A
                public final void LIZJ(Configuration configuration, AnnieCard annieCard) {
                    Intrinsics.checkNotNullParameter(annieCard, "annieCard");
                }
            };
        }
        this.LJ = interfaceC1538670q2A;
    }
}
