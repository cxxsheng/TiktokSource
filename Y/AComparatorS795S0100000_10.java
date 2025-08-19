package Y;

import X.C0H10;
import X.C409910FvW;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameProviderMethodPriority;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes3.dex */
public class AComparatorS795S0100000_10 implements Comparator {
    public final int $t;
    public Object l0;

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
            default:
                return 0;
        }
    }

    public AComparatorS795S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int compare$0(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        C409910FvW c409910FvW = (C409910FvW) ((C0H10) aComparatorS795S0100000_10.l0).LJI.get(obj);
        C409910FvW c409910FvW2 = (C409910FvW) ((C0H10) aComparatorS795S0100000_10.l0).LJI.get(obj2);
        if (c409910FvW == null) {
            if (c409910FvW2 == null) {
                return 0;
            }
            return 1;
        }
        if (c409910FvW2 == null) {
            return -1;
        }
        int iSignum = (int) Math.signum(c409910FvW.LIZJ - c409910FvW2.LIZJ);
        if (iSignum != 0) {
            return iSignum;
        }
        return (int) Math.signum(c409910FvW.LIZLLL - c409910FvW2.LIZLLL);
    }

    public static final int compare$1(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        Class<?> cls = obj.getClass();
        String name = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority = (CloudGameProviderMethodPriority) cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        int iValueOf = 0;
        if (cloudGameProviderMethodPriority != null) {
            numValueOf = Integer.valueOf(cloudGameProviderMethodPriority.priority());
        } else {
            numValueOf = 0;
        }
        Class<?> cls2 = obj2.getClass();
        String name2 = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes2 = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority2 = (CloudGameProviderMethodPriority) cls2.getMethod(name2, (Class[]) Arrays.copyOf(parameterTypes2, parameterTypes2.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        if (cloudGameProviderMethodPriority2 != null) {
            iValueOf = Integer.valueOf(cloudGameProviderMethodPriority2.priority());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, iValueOf);
    }

    public static final int compare$2(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        Class<?> cls = obj.getClass();
        String name = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority = (CloudGameProviderMethodPriority) cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        int iValueOf = 0;
        if (cloudGameProviderMethodPriority != null) {
            numValueOf = Integer.valueOf(cloudGameProviderMethodPriority.priority());
        } else {
            numValueOf = 0;
        }
        Class<?> cls2 = obj2.getClass();
        String name2 = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes2 = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority2 = (CloudGameProviderMethodPriority) cls2.getMethod(name2, (Class[]) Arrays.copyOf(parameterTypes2, parameterTypes2.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        if (cloudGameProviderMethodPriority2 != null) {
            iValueOf = Integer.valueOf(cloudGameProviderMethodPriority2.priority());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, iValueOf);
    }

    public static final int compare$3(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        Class<?> cls = obj.getClass();
        String name = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority = (CloudGameProviderMethodPriority) cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        int iValueOf = 0;
        if (cloudGameProviderMethodPriority != null) {
            numValueOf = Integer.valueOf(cloudGameProviderMethodPriority.priority());
        } else {
            numValueOf = 0;
        }
        Class<?> cls2 = obj2.getClass();
        String name2 = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes2 = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority2 = (CloudGameProviderMethodPriority) cls2.getMethod(name2, (Class[]) Arrays.copyOf(parameterTypes2, parameterTypes2.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        if (cloudGameProviderMethodPriority2 != null) {
            iValueOf = Integer.valueOf(cloudGameProviderMethodPriority2.priority());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, iValueOf);
    }

    public static final int compare$4(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        Class<?> cls = obj.getClass();
        String name = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority = (CloudGameProviderMethodPriority) cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        int iValueOf = 0;
        if (cloudGameProviderMethodPriority != null) {
            numValueOf = Integer.valueOf(cloudGameProviderMethodPriority.priority());
        } else {
            numValueOf = 0;
        }
        Class<?> cls2 = obj2.getClass();
        String name2 = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes2 = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority2 = (CloudGameProviderMethodPriority) cls2.getMethod(name2, (Class[]) Arrays.copyOf(parameterTypes2, parameterTypes2.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        if (cloudGameProviderMethodPriority2 != null) {
            iValueOf = Integer.valueOf(cloudGameProviderMethodPriority2.priority());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, iValueOf);
    }

    public static final int compare$5(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        Class<?> cls = obj.getClass();
        String name = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority = (CloudGameProviderMethodPriority) cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        int iValueOf = 0;
        if (cloudGameProviderMethodPriority != null) {
            numValueOf = Integer.valueOf(cloudGameProviderMethodPriority.priority());
        } else {
            numValueOf = 0;
        }
        Class<?> cls2 = obj2.getClass();
        String name2 = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes2 = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority2 = (CloudGameProviderMethodPriority) cls2.getMethod(name2, (Class[]) Arrays.copyOf(parameterTypes2, parameterTypes2.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        if (cloudGameProviderMethodPriority2 != null) {
            iValueOf = Integer.valueOf(cloudGameProviderMethodPriority2.priority());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, iValueOf);
    }

    public static final int compare$6(AComparatorS795S0100000_10 aComparatorS795S0100000_10, Object obj, Object obj2) {
        Integer numValueOf;
        Class<?> cls = obj.getClass();
        String name = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority = (CloudGameProviderMethodPriority) cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        int iValueOf = 0;
        if (cloudGameProviderMethodPriority != null) {
            numValueOf = Integer.valueOf(cloudGameProviderMethodPriority.priority());
        } else {
            numValueOf = 0;
        }
        Class<?> cls2 = obj2.getClass();
        String name2 = ((Method) aComparatorS795S0100000_10.l0).getName();
        Class<?>[] parameterTypes2 = ((Method) aComparatorS795S0100000_10.l0).getParameterTypes();
        CloudGameProviderMethodPriority cloudGameProviderMethodPriority2 = (CloudGameProviderMethodPriority) cls2.getMethod(name2, (Class[]) Arrays.copyOf(parameterTypes2, parameterTypes2.length)).getAnnotation(CloudGameProviderMethodPriority.class);
        if (cloudGameProviderMethodPriority2 != null) {
            iValueOf = Integer.valueOf(cloudGameProviderMethodPriority2.priority());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, iValueOf);
    }
}
