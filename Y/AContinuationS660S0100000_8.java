package Y;

import android.content.Intent;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.ActiveStatusFriendViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberVideoChatViewModel;
import com.ss.android.ugc.aweme.legoImp.task.CoroutineOptTask;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenCropActivity;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AContinuationS660S0100000_8 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            default:
                return null;
        }
    }

    public AContinuationS660S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        Function1 function1 = (Function1) aContinuationS660S0100000_8.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        function1.invoke(result);
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        CoroutineOptTask coroutineOptTask = (CoroutineOptTask) aContinuationS660S0100000_8.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        coroutineOptTask.runInMainThread((String) result);
        return null;
    }

    public static final Object then$1(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((GroupAtMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(task.getResult());
        } else {
            ((GroupAtMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            ((GroupAtMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt___CollectionsKt.sortedWith((Iterable) result, new AComparatorS793S0100000_8((GroupAtMemberListViewModel) aContinuationS660S0100000_8.l0, 15)));
        } else {
            ((GroupAtMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((GroupListViewModel) aContinuationS660S0100000_8.l0).i.postValue(task.getResult());
        } else {
            ((GroupListViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((GroupMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(task.getResult());
        } else {
            ((GroupMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((GroupMemberVideoChatViewModel) aContinuationS660S0100000_8.l0).i.postValue(task.getResult());
        } else {
            ((GroupMemberVideoChatViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((GroupMemberVideoChatViewModel) aContinuationS660S0100000_8.l0).i.postValue(task.getResult());
        } else {
            ((GroupMemberVideoChatViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((ActiveStatusFriendViewModel) aContinuationS660S0100000_8.l0).i.postValue(task.getResult());
        } else {
            ((ActiveStatusFriendViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) aContinuationS660S0100000_8.l0;
            int i = groupMemberListViewModel.f;
            if (i != 15 && i != 14) {
                groupMemberListViewModel.i.postValue(task.getResult());
            } else {
                groupMemberListViewModel.i.postValue(MemberListUtil.LIZLLL((List) task.getResult(), true));
            }
        } else {
            ((GroupMemberListViewModel) aContinuationS660S0100000_8.l0).i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS660S0100000_8 aContinuationS660S0100000_8, Task task) {
        CharSequence charSequence;
        if (task.isCompleted() && (charSequence = (CharSequence) ((Pair) task.getResult()).getFirst()) != null && charSequence.length() != 0) {
            Intent intent = new Intent();
            intent.setData(Uri.fromFile(new File((String) ((Pair) task.getResult()).getFirst())));
            ((TeenCropActivity) aContinuationS660S0100000_8.l0).setResult(-1, intent);
            ((TeenCropActivity) aContinuationS660S0100000_8.l0).finish();
            return null;
        }
        if (task.isCompleted()) {
            TeenCropActivity teenCropActivity = (TeenCropActivity) aContinuationS660S0100000_8.l0;
            DmtToast.makeNeutralToast(teenCropActivity, teenCropActivity.getString(((Number) ((Pair) task.getResult()).getSecond()).intValue())).show();
            return null;
        }
        TeenCropActivity teenCropActivity2 = (TeenCropActivity) aContinuationS660S0100000_8.l0;
        DmtToast.makeNeutralToast(teenCropActivity2, teenCropActivity2.getString(R.string.__res_0x7f11898f)).show();
        return null;
    }
}
