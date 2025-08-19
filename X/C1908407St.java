package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.VSTextViewWapperBarrage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07St, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1908407St extends VSTextViewWapperBarrage implements InterfaceC1609690rsi, C07T5, InterfaceC1908907Sy {
    public final float LJJII;
    public final C07SV LJJIII;
    public final C07SS LJJIIJ;
    public float LJJIIJZLJL;
    public final float LJJIIZ;

    @Override // X.InterfaceC1908907Sy
    public final int[] LIZLLL() {
        return this.LJJIII.LJFF;
    }

    @Override // X.C07T5
    public final boolean LIZ() {
        if (this.LJJIIJZLJL < this.LJJII) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1609690rsi
    public final void LJFF(float f) {
        this.LJJIIJZLJL += f;
    }

    @Override // X.InterfaceC1609690rsi
    public final boolean LIZJ(int i) {
        if (this.LJJIIJZLJL < this.LJJII && Math.abs((this.LJFF.centerX() - (this.LJIIL.LIZIZ * 2)) - (i / 2)) < this.LJJIIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1908407St(View view, C1607110roY config, C07SV danmakuSettingConfig, CharSequence textContent, C07SS c07ss) {
        super(view, config);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(danmakuSettingConfig, "danmakuSettingConfig");
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        this.LJJII = 5000.0f;
        this.LJJIII = danmakuSettingConfig;
        this.LJJIIJ = c07ss;
        this.LJJIIZ = 6.0f;
    }
}
