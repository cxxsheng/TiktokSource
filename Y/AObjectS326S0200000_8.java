package Y;

import X.AnonymousClass0974;
import X.C034J;
import X.C0F98;
import X.C0F99;
import X.C0FTJ;
import X.C0FTL;
import X.C0FTX;
import X.C0FYF;
import X.C1EDX;
import X.C2219741BnV;
import X.C370450EXo;
import X.C384570Evk;
import X.C384760Ew3;
import X.C385960Exz;
import X.C388910F6o;
import X.C389380F8j;
import X.C389490F8u;
import X.C398450Fd2;
import X.C408301ba;
import X.C808090VgC;
import Y.AObjectS101S0000000_1;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.kmp.aweme.AwemeStructV2;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerDetailPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public class AObjectS326S0200000_8 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        Function0 function0 = (Function0) aObjectS326S0200000_8.l0;
        ((AnonymousClass0974) aObjectS326S0200000_8.l1).setValue(Boolean.FALSE);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        final Function1 function1 = (Function1) aObjectS326S0200000_8.l0;
        final Function1 function12 = (Function1) aObjectS326S0200000_8.l1;
        new C0FYF();
        C0FYF.LIZIZ(new AObjectS104S0000000_8(4));
        C034J.LIZ = new Function1() { // from class: X.034I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function1 function13 = function1;
                Function1 function14 = function12;
                List it = (List) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!it.isEmpty()) {
                    String strRelease = "";
                    int i = 0;
                    for (Object obj2 : it) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append((String) obj2);
                        strRelease = StringBuilderCache.release(sb);
                        if (i <= it.size() - 1) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append('|');
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        i = i2;
                    }
                    function13.invoke(strRelease);
                    function14.invoke(Integer.valueOf(it.size()));
                }
                C034J.LIZ = new AObjectS101S0000000_1(0);
                return Unit.INSTANCE;
            }
        };
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS326S0200000_8.l0;
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS326S0200000_8.l1;
        booleanRef.element = false;
        anonymousClass0974.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        return new ViewModelProvider((Fragment) aObjectS326S0200000_8.l0).get("danmaku_list_vm", JvmClassMappingKt.getJavaClass((KClass) aObjectS326S0200000_8.l1));
    }

    public static final Object invoke$8(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        return new ViewModelProvider((Fragment) aObjectS326S0200000_8.l0).get("danmaku_list_vm", JvmClassMappingKt.getJavaClass((KClass) aObjectS326S0200000_8.l1));
    }

    public static final Object invoke$6(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        ViewModelStoreOwner viewModelStoreOwnerLIZ;
        LifecycleOwner parent = ((EzViewHolder) aObjectS326S0200000_8.l0).getParent();
        if (parent != null && (viewModelStoreOwnerLIZ = C398450Fd2.LIZ(parent)) != null) {
            return new ViewModelProvider(viewModelStoreOwnerLIZ).get("danmaku_list_vm", JvmClassMappingKt.getJavaClass((KClass) aObjectS326S0200000_8.l1));
        }
        throw new RuntimeException("Can not find ViewModelStoreOwner from current EzViewHolder");
    }

    public static final Object invoke$5(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        ServiceAccount serviceAccount = (ServiceAccount) aObjectS326S0200000_8.l0;
        C0F99 c0f99 = (C0F99) ((Lazy) aObjectS326S0200000_8.l1).getValue();
        c0f99.getClass();
        Intrinsics.checkNotNullParameter(serviceAccount, "serviceAccount");
        C389490F8u.LIZ(new SubScribeManagerDetailPageEnterParam(serviceAccount, c0f99.d, serviceAccount.LIZ, serviceAccount.LIZIZ, 112));
        String str = serviceAccount.LIZ;
        String str2 = serviceAccount.LIZIZ;
        String strAl1 = c0f99.al1(serviceAccount);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C389380F8j.LIZIZ("notice_id", str, linkedHashMap);
        C389380F8j.LIZIZ("notice_name", str2, linkedHashMap);
        C389380F8j.LIZIZ("notice_status", strAl1, linkedHashMap);
        C384760Ew3.LIZIZ.onEvent("notice_manage_cell_click", linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$2(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS326S0200000_8.l0;
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aObjectS326S0200000_8.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanCommit(selectedItems)  + awemeList length ");
        sb.append(((SnapshotStateList) objectRef.element).size());
        C370450EXo.LIZ(StringBuilderCache.release(sb));
        if (C408301ba.LIZ((Map) objectRef2.element)) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) objectRef2.element).entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    String str = ((AwemeStructV2) ((SnapshotStateList) objectRef.element).get(((Number) entry.getKey()).intValue())).LIZ;
                    if (str == null) {
                        str = "";
                    }
                    arrayList.add(str);
                }
            }
            C034J.LIZ.invoke(arrayList);
        }
        IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
        if (iPlayerFeedbackKmpService != null) {
            iPlayerFeedbackKmpService.back();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    public static final Object invoke$4(AObjectS326S0200000_8 aObjectS326S0200000_8) {
        Integer numLJJIIJZLJL;
        Subcategory subcategory = (Subcategory) aObjectS326S0200000_8.l0;
        C0F98 c0f98 = (C0F98) ((Lazy) aObjectS326S0200000_8.l1).getValue();
        c0f98.getClass();
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        final ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C0FTJ c0ftj = new C0FTJ(12, 12, 12);
        ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
        if (iCommonSubscribePlatformService != null) {
            numLJJIIJZLJL = iCommonSubscribePlatformService.LJJIIJZLJL();
        } else {
            numLJJIIJZLJL = null;
        }
        C0FTL c0ftl = new C0FTL("60%", null, c0ftj, null, false, 0, new C1EDX() { // from class: X.0F9O
            @Override // X.C1EDX
            public final Function0<Boolean> LIZ() {
                return null;
            }

            @Override // X.C1EDX
            public final Function0<Unit> LIZIZ() {
                return null;
            }

            @Override // X.C1EDX
            public final void onHide() {
            }

            @Override // X.C1EDX
            public final void onShow() {
            }
        }, new C0FTX(null, null, numLJJIIJZLJL, bool, bool, 3), 14330);
        objectRef.element = C2219741BnV.LIZIZ(new ComposableLambdaImpl(-1411828900, new AObjectS17S0500000_8(subcategory, parcelableSnapshotMutableStateLJ, c0f98, c0ftl, objectRef, 0), true), c0ftl);
        return Unit.INSTANCE;
    }

    public AObjectS326S0200000_8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
