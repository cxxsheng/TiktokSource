package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;

/* renamed from: X.16mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20915216mB {
    public final PlayMode LIZ;

    public final String LIZIZ() {
        if (this instanceof C20918416mh) {
            return "vote";
        }
        if (this instanceof C20917516mY) {
            return "customize_pk";
        }
        if (this instanceof C20915416mD) {
            return "activity_pk";
        }
        if (this instanceof C20918116me) {
            return "compete";
        }
        if (this instanceof C20918316mg) {
            return "focus_gift";
        }
        if (this instanceof C20915316mC) {
            return "cooperation";
        }
        if (this instanceof C20919316mq) {
            return "cohost_game";
        }
        if (this instanceof C20918516mi) {
            return "c_position";
        }
        if (this.LIZ == PlayMode.TEAM_PK) {
            return "team_pk";
        }
        return "routine_pk";
    }

    public AbstractC20915216mB(PlayMode playMode) {
        this.LIZ = playMode;
    }

    public final boolean LIZ(AbstractC20915216mB abstractC20915216mB) {
        if (!(this instanceof C20918816ml) || !(abstractC20915216mB instanceof C20918816ml)) {
            if (!(this instanceof C20918416mh) || !(abstractC20915216mB instanceof C20918416mh)) {
                if (!(this instanceof C20915416mD) || !(abstractC20915216mB instanceof C20915416mD)) {
                    if (!(this instanceof C20917516mY) || !(abstractC20915216mB instanceof C20917516mY)) {
                        if (!(this instanceof C20918116me) || !(abstractC20915216mB instanceof C20918116me)) {
                            if (!(this instanceof C20915316mC) || !(abstractC20915216mB instanceof C20915316mC)) {
                                if (!(this instanceof C20918316mg) || !(abstractC20915216mB instanceof C20918316mg)) {
                                    if (!(this instanceof C20918616mj) || !(abstractC20915216mB instanceof C20918616mj)) {
                                        if (!(this instanceof C20919316mq) || !(abstractC20915216mB instanceof C20919316mq)) {
                                            if ((this instanceof C20918516mi) && (abstractC20915216mB instanceof C20918516mi)) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        return true;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
