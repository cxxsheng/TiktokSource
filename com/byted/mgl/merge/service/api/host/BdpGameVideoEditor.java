package com.byted.mgl.merge.service.api.host;

import android.util.Size;

/* loaded from: classes30.dex */
public interface BdpGameVideoEditor {
    int addAudioTrack(String str, int i, int i2, int i3, int i4);

    int addImageSticker(String str, float f, float f2, float f3, float f4);

    boolean cancel();

    boolean compile(String str, Size size, BdpGameVideoEditorListener bdpGameVideoEditorListener);

    void destroy();

    int init(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, float[] fArr);

    int prepare();

    int run(String str, BdpGameVideoEditorListener bdpGameVideoEditorListener);
}
