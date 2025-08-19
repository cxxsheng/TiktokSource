package X;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.utils.EffectHelperKt;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314990CGg {
    public static final Map<AvatarGender, Sticker> LIZ = new LinkedHashMap();
    public static Sticker LIZIZ;

    @JvmStatic
    public static final void LIZ(InterfaceC315010CGi interfaceC315010CGi) {
        final WeakReference weakReference;
        Sticker sticker = LIZIZ;
        if (sticker != null) {
            if (interfaceC315010CGi != null) {
                interfaceC315010CGi.LIZIZ(sticker);
                return;
            }
            return;
        }
        if (interfaceC315010CGi != null) {
            weakReference = new WeakReference(interfaceC315010CGi);
        } else {
            weakReference = null;
        }
        String str = C0CGU.LIZ;
        InterfaceC315010CGi interfaceC315010CGi2 = new InterfaceC315010CGi() { // from class: X.0CGh
            @Override // X.InterfaceC315010CGi
            public final void LIZIZ(Sticker sticker2) {
                InterfaceC315010CGi interfaceC315010CGi3;
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                C314990CGg.LIZIZ = sticker2;
                WeakReference<InterfaceC315010CGi> weakReference2 = weakReference;
                if (weakReference2 != null && (interfaceC315010CGi3 = weakReference2.get()) != null) {
                    interfaceC315010CGi3.LIZIZ(sticker2);
                }
            }

            @Override // X.InterfaceC315010CGi
            public final void onError(Exception e) {
                InterfaceC315010CGi interfaceC315010CGi3;
                Intrinsics.checkNotNullParameter(e, "e");
                WeakReference<InterfaceC315010CGi> weakReference2 = weakReference;
                if (weakReference2 != null && (interfaceC315010CGi3 = weakReference2.get()) != null) {
                    interfaceC315010CGi3.onError(e);
                }
            }
        };
        LiveEffectContextFactoryType liveEffectContextFactoryType = LiveEffectContextFactoryType.DEFAULT;
        EffectHelperKt.effectService(liveEffectContextFactoryType).getLiveComposerPresenter().syncLiveStickers("livedigitavatar", new C1480420oWD(str, EffectHelperKt.effectManager(liveEffectContextFactoryType), interfaceC315010CGi2));
    }

    @JvmStatic
    public static final void LIZIZ(final AvatarGender gender, InterfaceC315010CGi interfaceC315010CGi) {
        final WeakReference weakReference;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Sticker sticker = (Sticker) ((LinkedHashMap) LIZ).get(gender);
        if (sticker != null) {
            if (interfaceC315010CGi != null) {
                interfaceC315010CGi.LIZIZ(sticker);
                return;
            }
            return;
        }
        if (interfaceC315010CGi != null) {
            weakReference = new WeakReference(interfaceC315010CGi);
        } else {
            weakReference = null;
        }
        String stickId = gender.getStickId();
        InterfaceC315010CGi interfaceC315010CGi2 = new InterfaceC315010CGi() { // from class: X.0CGf
            @Override // X.InterfaceC315010CGi
            public final void LIZIZ(Sticker sticker2) {
                InterfaceC315010CGi interfaceC315010CGi3;
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                C314990CGg.LIZ.put(gender, sticker2);
                WeakReference<InterfaceC315010CGi> weakReference2 = weakReference;
                if (weakReference2 != null && (interfaceC315010CGi3 = weakReference2.get()) != null) {
                    interfaceC315010CGi3.LIZIZ(sticker2);
                }
            }

            @Override // X.InterfaceC315010CGi
            public final void onError(Exception e) {
                InterfaceC315010CGi interfaceC315010CGi3;
                Intrinsics.checkNotNullParameter(e, "e");
                WeakReference<InterfaceC315010CGi> weakReference2 = weakReference;
                if (weakReference2 != null && (interfaceC315010CGi3 = weakReference2.get()) != null) {
                    interfaceC315010CGi3.onError(e);
                }
            }
        };
        LiveEffectContextFactoryType liveEffectContextFactoryType = LiveEffectContextFactoryType.DEFAULT;
        EffectHelperKt.effectService(liveEffectContextFactoryType).getLiveComposerPresenter().syncLiveStickers("livedigitavatar", new C1480420oWD(stickId, EffectHelperKt.effectManager(liveEffectContextFactoryType), interfaceC315010CGi2));
    }
}
