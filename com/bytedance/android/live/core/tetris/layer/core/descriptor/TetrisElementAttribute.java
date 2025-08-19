package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import X.InterfaceC16002068f;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;

/* loaded from: classes34.dex */
public interface TetrisElementAttribute extends InterfaceC16002068f {

    /* renamed from: com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isServiceTetris(TetrisElementAttribute tetrisElementAttribute) {
            return false;
        }

        public static boolean $default$recyclable(TetrisElementAttribute tetrisElementAttribute) {
            return false;
        }
    }

    Tetris LIZ();

    boolean isServiceTetris();

    boolean recyclable();
}
