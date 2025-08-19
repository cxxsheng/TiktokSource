package X;

/* renamed from: X.0c8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1004470c8Y {
    public int clickedCSpu;
    public int clickedCard;
    public int collected;
    public int disliked;
    public long showTimeStamp;
    public int skipped;
    public long stayTime;

    public abstract String format();

    public abstract String getId();

    public final int getClickedCSpu() {
        return this.clickedCSpu;
    }

    public final int getClickedCard() {
        return this.clickedCard;
    }

    public final int getCollected() {
        return this.collected;
    }

    public final int getDisliked() {
        return this.disliked;
    }

    public final long getShowTimeStamp() {
        return this.showTimeStamp;
    }

    public final int getSkipped() {
        return this.skipped;
    }

    public final long getStayTime() {
        return this.stayTime;
    }

    public final void setClickedCSpu(int i) {
        this.clickedCSpu = i;
    }

    public final void setClickedCard(int i) {
        this.clickedCard = i;
    }

    public final void setCollected(int i) {
        this.collected = i;
    }

    public final void setDisliked(int i) {
        this.disliked = i;
    }

    public final void setShowTimeStamp(long j) {
        this.showTimeStamp = j;
    }

    public final void setSkipped(int i) {
        this.skipped = i;
    }

    public final void setStayTime(long j) {
        this.stayTime = j;
    }
}
