package X;

/* renamed from: X.0rVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1595250rVQ implements InterfaceC1595370rVc {
    public transient boolean isReviewing;
    public transient long reviewingTime;

    @Override // X.InterfaceC1595370rVc
    public long getReviewingTime() {
        return this.reviewingTime;
    }

    @Override // X.InterfaceC1595370rVc
    public boolean isReviewing() {
        return this.isReviewing;
    }

    public void setReviewing(boolean z) {
        this.isReviewing = z;
    }

    public void setReviewingTime(long j) {
        this.reviewingTime = j;
    }
}
