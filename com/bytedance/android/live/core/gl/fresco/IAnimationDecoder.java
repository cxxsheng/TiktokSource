package com.bytedance.android.live.core.gl.fresco;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* loaded from: classes5.dex */
public interface IAnimationDecoder {
    void decode(Uri uri, Function4<? super Uri, ? super Bitmap, ? super Integer, ? super Integer, Unit> function4);
}
