package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314820CFp {
    public long LIZIZ;
    public InterfaceC314900CFx LIZ = null;
    public final C314860CFt LIZJ = new InterfaceC315010CGi() { // from class: X.0CFt
        @Override // X.InterfaceC315010CGi
        public final void LIZIZ(Sticker sticker) {
            Intrinsics.checkNotNullParameter(sticker, "sticker");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预下载recognition识别道具success，耗时 ");
            sb.append(System.currentTimeMillis() - this.LIZ.LIZIZ);
            sb.append("ms");
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            InterfaceC314900CFx interfaceC314900CFx = this.LIZ.LIZ;
            if (interfaceC314900CFx != null) {
                interfaceC314900CFx.LIZ(sticker);
            }
        }

        @Override // X.InterfaceC315010CGi
        public final void onError(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预下载recognition识别道具fail，耗时 ");
            sb.append(System.currentTimeMillis() - this.LIZ.LIZIZ);
            sb.append("ms");
            ALogger.w("KtvDigitAvatar", StringBuilderCache.release(sb), e);
            InterfaceC314900CFx interfaceC314900CFx = this.LIZ.LIZ;
            if (interfaceC314900CFx != null) {
                interfaceC314900CFx.LIZLLL(e);
            }
        }
    };
    public final Map<AvatarGender, InterfaceC315010CGi> LIZLLL = new LinkedHashMap();

    public final void LIZ(final AvatarGender avatarGender) {
        if (((LinkedHashMap) C314990CGg.LIZ).get(avatarGender) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始预下载");
            sb.append(avatarGender);
            sb.append(" avatar形象道具(stickId=");
            sb.append(avatarGender.getStickId());
            sb.append(')');
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            System.currentTimeMillis();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final InterfaceC314900CFx interfaceC314900CFx = this.LIZ;
            InterfaceC315010CGi interfaceC315010CGi = new InterfaceC315010CGi(avatarGender, jCurrentTimeMillis, interfaceC314900CFx) { // from class: X.0CFr
                public final AvatarGender LIZ;
                public final long LIZIZ;
                public final InterfaceC314900CFx LIZJ;

                @Override // X.InterfaceC315010CGi
                public final void LIZIZ(Sticker sticker) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("预下载");
                    sb2.append(this.LIZ);
                    sb2.append(" avatar形象道具(stickId=");
                    sb2.append(this.LIZ.getStickId());
                    sb2.append(")success，耗时 ");
                    sb2.append(System.currentTimeMillis() - this.LIZIZ);
                    sb2.append("ms");
                    ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb2));
                    InterfaceC314900CFx interfaceC314900CFx2 = this.LIZJ;
                    if (interfaceC314900CFx2 != null) {
                        interfaceC314900CFx2.LIZIZ(this.LIZ, sticker);
                    }
                }

                @Override // X.InterfaceC315010CGi
                public final void onError(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("预下载");
                    sb2.append(this.LIZ);
                    sb2.append(" avatar形象道具(stickId=");
                    sb2.append(this.LIZ.getStickId());
                    sb2.append(")fail，耗时 ");
                    sb2.append(System.currentTimeMillis() - this.LIZIZ);
                    sb2.append("ms");
                    ALogger.w("KtvDigitAvatar", StringBuilderCache.release(sb2), e);
                    InterfaceC314900CFx interfaceC314900CFx2 = this.LIZJ;
                    if (interfaceC314900CFx2 != null) {
                        interfaceC314900CFx2.LIZJ(this.LIZ, e);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(avatarGender, "gender");
                    this.LIZ = avatarGender;
                    this.LIZIZ = jCurrentTimeMillis;
                    this.LIZJ = interfaceC314900CFx;
                }
            };
            this.LIZLLL.put(avatarGender, interfaceC315010CGi);
            C314990CGg.LIZIZ(avatarGender, interfaceC315010CGi);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(avatarGender);
        sb2.append(" avatar形象道具(stickId=");
        sb2.append(avatarGender.getStickId());
        sb2.append(")已经下载好了，不需要预下载, stickId=");
        sb2.append(avatarGender.getStickId());
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb2));
    }
}
