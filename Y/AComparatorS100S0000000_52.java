package Y;

import X.AbstractC2374541Hqb;
import X.C1IPK;
import X.C2371091Hl2;
import X.C2373221HoT;
import bytedance.jvm.time.OffsetDateTime;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AComparatorS100S0000000_52 implements Comparator {
    public final int $t;

    public static final int compare$1(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        return OffsetDateTime.LIZIZ((OffsetDateTime) obj, (OffsetDateTime) obj2);
    }

    public static final boolean equals$0(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj) {
        return obj == aComparatorS100S0000000_52;
    }

    public static final boolean equals$1(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj) {
        return obj == aComparatorS100S0000000_52;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            case 5:
                return compare$5(this, obj, obj2);
            case 6:
                return compare$6(this, obj, obj2);
            case 7:
                return compare$7(this, obj, obj2);
            case 8:
                return compare$8(this, obj, obj2);
            default:
                return 0;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        switch (this.$t) {
            case 7:
                return equals$0(this, obj);
            case 8:
                return equals$1(this, obj);
            default:
                return super.equals(obj);
        }
    }

    public AComparatorS100S0000000_52(int i) {
        this.$t = i;
    }

    public static final int compare$8(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        obj.getClass();
        throw null;
    }

    public static final int compare$0(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        return Intrinsics.compare(((C1IPK) obj).LIZIZ, ((C1IPK) obj2).LIZIZ);
    }

    public static final int compare$3(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        return (int) (((C2371091Hl2) obj).LIZ - ((C2371091Hl2) obj2).LIZ);
    }

    public static final int compare$4(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        return (int) (((C2371091Hl2) obj).LIZ - ((C2371091Hl2) obj2).LIZ);
    }

    public static final int compare$7(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        return ((C2373221HoT) obj).LIZ - ((C2373221HoT) obj2).LIZ;
    }

    public static final int compare$2(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        return ((AbstractC2374541Hqb) obj).LIZJ().compareTo(((AbstractC2374541Hqb) obj2).LIZJ());
    }

    public static final int compare$5(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        long diamondCount;
        long diamondCount2;
        GiftMessage giftMessage = (GiftMessage) obj;
        GiftMessage giftMessage2 = (GiftMessage) obj2;
        if (giftMessage != null && giftMessage2 != null) {
            if (giftMessage.getGift() != null) {
                diamondCount = giftMessage.getGift().getDiamondCount();
            } else {
                diamondCount = 0;
            }
            if (giftMessage2.getGift() != null) {
                diamondCount2 = giftMessage2.getGift().getDiamondCount();
            } else {
                diamondCount2 = 0;
            }
            if (diamondCount != diamondCount2) {
                return (int) (diamondCount2 - diamondCount);
            }
            if (giftMessage.getGiftTimeStamp() - giftMessage2.getGiftTimeStamp() > 0) {
                return 1;
            }
            return -1;
        }
        return -1;
    }

    public static final int compare$6(AComparatorS100S0000000_52 aComparatorS100S0000000_52, Object obj, Object obj2) {
        long diamondCount;
        long diamondCount2;
        GiftMessage giftMessage = (GiftMessage) obj;
        GiftMessage giftMessage2 = (GiftMessage) obj2;
        if (giftMessage != null && giftMessage2 != null) {
            if (giftMessage.getGift() != null) {
                diamondCount = giftMessage.getGift().getDiamondCount();
            } else {
                diamondCount = 0;
            }
            if (giftMessage2.getGift() != null) {
                diamondCount2 = giftMessage2.getGift().getDiamondCount();
            } else {
                diamondCount2 = 0;
            }
            if (diamondCount != diamondCount2) {
                return (int) (diamondCount2 - diamondCount);
            }
            if (giftMessage.getGiftTimeStamp() - giftMessage2.getGiftTimeStamp() > 0) {
                return 1;
            }
            return -1;
        }
        return -1;
    }
}
