package com.alibaba.android.vlayout.graduallyrender;

/* loaded from: classes15.dex */
public interface GraduallyRenderCard {
    void clearMeasureInfo();

    void detachAndScrapAttachedViews();

    void doPreRender(int i, int i2);

    int getClipScrollSpaceToGraduallyLayoutDirection();

    int getGraduallyLayoutDirection();

    int getRenderState();

    boolean getShouldGraduallyRender();

    void recycleViews();

    void setMeasureInfo(MeasureInfo measureInfo);

    void setShouldGraduallyRender(boolean z);

    void startRender(int i);

    public static final class DefaultImpls {
        public static /* synthetic */ void doPreRender$default(GraduallyRenderCard graduallyRenderCard, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 1;
                }
                graduallyRenderCard.doPreRender(i, i2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPreRender");
        }
    }
}
