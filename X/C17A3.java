package X;

import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revlink.impl.behavior.IconResMode;
import com.bytedance.android.live.revlink.impl.behavior.IvPkId;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17A3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A3 {
    public final C17A9 LIZ;
    public final C17A1 LIZIZ;
    public LottieAnimationView LIZJ;

    public final C17A2 LIZ() {
        LottieAnimationView lottieAnimationView = this.LIZJ;
        if (lottieAnimationView != null) {
            return new C17A2(lottieAnimationView);
        }
        return null;
    }

    public final void LIZJ(float f) {
        this.LIZ.LJIIIIZZ(f);
    }

    public final void LIZIZ(float f) {
        C17A2 c17a2LIZ = LIZ();
        if (c17a2LIZ != null) {
            c17a2LIZ.LJIIIIZZ(f);
        }
    }

    public C17A3(C17A9 mainButton, C17A1 helper) {
        Intrinsics.checkNotNullParameter(mainButton, "mainButton");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = mainButton;
        this.LIZIZ = helper;
    }

    public final Disposable LIZLLL(C17A5 iconRes, IvPkId ivPkId, boolean z) {
        Integer num;
        IImageModel iImageModel;
        Integer num2;
        IImageModel iImageModel2;
        C17A2 c17a2LIZ;
        IImageModel iImageModel3;
        IImageModel iImageModel4;
        Intrinsics.checkNotNullParameter(iconRes, "iconRes");
        Intrinsics.checkNotNullParameter(ivPkId, "ivPkId");
        if (z) {
            if (ivPkId == IvPkId.BAK) {
                InterfaceC212565180i interfaceC212565180i = new InterfaceC212565180i() { // from class: X.17AE
                    @Override // X.InterfaceC212565180i
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC212565180i
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC212565180i
                    public final void LIZ() {
                        this.LIZ.LIZIZ(0.0f);
                    }

                    @Override // X.InterfaceC212565180i
                    public final void LIZJ() {
                        this.LIZ.LIZIZ(1.0f);
                        this.LIZ.LIZ.LJFF();
                    }
                };
                IconResMode iconResMode = iconRes.LIZ;
                if (iconResMode == IconResMode.IMAGE_MODEL && (iImageModel4 = iconRes.LIZIZ) != null) {
                    C17A2 c17a2LIZ2 = LIZ();
                    if (c17a2LIZ2 == null) {
                        return null;
                    }
                    return c17a2LIZ2.LJII(iImageModel4, interfaceC212565180i);
                }
                if (iconResMode != IconResMode.DRAWABLE) {
                    return null;
                }
                Integer num3 = iconRes.LIZJ;
                if (num3 != null) {
                    int iIntValue = num3.intValue();
                    C17A2 c17a2LIZ3 = LIZ();
                    if (c17a2LIZ3 != null) {
                        c17a2LIZ3.LJIILIIL(iIntValue);
                    }
                }
                interfaceC212565180i.LIZ();
                interfaceC212565180i.LIZJ();
                return null;
            }
            InterfaceC212565180i interfaceC212565180i2 = new InterfaceC212565180i() { // from class: X.17AD
                @Override // X.InterfaceC212565180i
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC212565180i
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC212565180i
                public final void LIZ() {
                    this.LIZ.LIZJ(0.0f);
                }

                @Override // X.InterfaceC212565180i
                public final void LIZJ() {
                    this.LIZ.LIZJ(1.0f);
                    C17A2 c17a2LIZ4 = this.LIZ.LIZ();
                    if (c17a2LIZ4 != null) {
                        c17a2LIZ4.LJFF();
                    }
                }
            };
            IconResMode iconResMode2 = iconRes.LIZ;
            if (iconResMode2 == IconResMode.IMAGE_MODEL && (iImageModel3 = iconRes.LIZIZ) != null) {
                return this.LIZ.LJII(iImageModel3, interfaceC212565180i2);
            }
            if (iconResMode2 != IconResMode.DRAWABLE) {
                return null;
            }
            Integer num4 = iconRes.LIZJ;
            if (num4 != null) {
                this.LIZ.LJIILIIL(num4.intValue());
            }
            interfaceC212565180i2.LIZ();
            interfaceC212565180i2.LIZJ();
            return null;
        }
        if (ivPkId == IvPkId.BAK) {
            IconResMode iconResMode3 = iconRes.LIZ;
            if (iconResMode3 == IconResMode.IMAGE_MODEL && (iImageModel2 = iconRes.LIZIZ) != null && (c17a2LIZ = LIZ()) != null) {
                c17a2LIZ.LJIIJ(iImageModel2);
            }
            if (iconResMode3 == IconResMode.DRAWABLE && (num2 = iconRes.LIZJ) != null) {
                int iIntValue2 = num2.intValue();
                C17A2 c17a2LIZ4 = LIZ();
                if (c17a2LIZ4 != null) {
                    c17a2LIZ4.LJIILIIL(iIntValue2);
                }
            }
            LIZIZ(1.0f);
            this.LIZ.LJFF();
        } else {
            IconResMode iconResMode4 = iconRes.LIZ;
            if (iconResMode4 == IconResMode.IMAGE_MODEL && (iImageModel = iconRes.LIZIZ) != null) {
                this.LIZ.LJIIJ(iImageModel);
            }
            if (iconResMode4 == IconResMode.DRAWABLE && (num = iconRes.LIZJ) != null) {
                this.LIZ.LJIILIIL(num.intValue());
            }
            LIZJ(1.0f);
            C17A2 c17a2LIZ5 = LIZ();
            if (c17a2LIZ5 != null) {
                c17a2LIZ5.LJFF();
                return null;
            }
        }
        return null;
    }
}
