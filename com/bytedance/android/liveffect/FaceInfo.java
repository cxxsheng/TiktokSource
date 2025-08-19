package com.bytedance.android.liveffect;

/* loaded from: classes8.dex */
public final class FaceInfo {
    public int faceCount;
    public Face[] faces;

    public final int getFaceCount() {
        return this.faceCount;
    }

    public final Face[] getFaces() {
        return this.faces;
    }

    public final void setFaceCount(int i) {
        this.faceCount = i;
    }

    public final void setFaces(Face[] faceArr) {
        this.faces = faceArr;
    }
}
