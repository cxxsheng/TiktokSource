package bytedance.jvm.time.format;

/* loaded from: classes49.dex */
public enum TextStyle {
    FULL(2, 0),
    FULL_STANDALONE(32770, 0),
    SHORT(1, 1),
    SHORT_STANDALONE(32769, 1),
    NARROW(4, 1),
    NARROW_STANDALONE(32772, 1);

    public final int calendarStyle;
    public final int zoneNameStyleIndex;

    public int toCalendarStyle() {
        return this.calendarStyle;
    }

    public int zoneNameStyleIndex() {
        return this.zoneNameStyleIndex;
    }

    public TextStyle asNormal() {
        return values()[ordinal() & (-2)];
    }

    public TextStyle asStandalone() {
        return values()[ordinal() | 1];
    }

    public boolean isStandalone() {
        if ((ordinal() & 1) == 1) {
            return true;
        }
        return false;
    }

    TextStyle(int i, int i2) {
        this.calendarStyle = i;
        this.zoneNameStyleIndex = i2;
    }
}
