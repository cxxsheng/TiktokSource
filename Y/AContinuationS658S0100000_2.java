package Y;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.comment.ui.KeyboardFastCommentAddDialog;
import com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMPhotoPreviewActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.OfflineDownloadCenterActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadingFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.group.view.CreateGroupDialog;
import com.ss.android.ugc.aweme.profile.ui.widget.OneLineInputDialog;
import com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AContinuationS658S0100000_2 implements Continuation {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object then$4(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        return ((Function1) aContinuationS658S0100000_2.l0).invoke(task);
    }

    public static final /* synthetic */ Object then$5(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        return ((Function1) aContinuationS658S0100000_2.l0).invoke(task);
    }

    public static final /* synthetic */ Object then$6(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        return ((Function1) aContinuationS658S0100000_2.l0).invoke(task);
    }

    @Override // bolts.Continuation
    public final Object then(Task<Void> task) {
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
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            default:
                return null;
        }
    }

    public AContinuationS658S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$2(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        ((OfflineDownloadCenterActivity) aContinuationS658S0100000_2.l0).Y3();
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        ((OfflineDownloadCenterActivity) aContinuationS658S0100000_2.l0).Y3();
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        ((OfflineDownloadCenterActivity) aContinuationS658S0100000_2.l0).Y3();
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        ((OfflineDownloadCenterActivity) aContinuationS658S0100000_2.l0).Y3();
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        EditText editText = ((KeyboardFastCommentAddDialog) aContinuationS658S0100000_2.l0).etInput;
        if (editText != null) {
            editText.requestFocus();
        }
        KeyboardUtils.openKeyboardImplicit(((KeyboardFastCommentAddDialog) aContinuationS658S0100000_2.l0).etInput);
        return null;
    }

    public static final Object then$10(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        EditText editText = ((CreateGroupDialog) aContinuationS658S0100000_2.l0).mInput;
        if (editText != null) {
            editText.requestFocus();
        }
        ((CreateGroupDialog) aContinuationS658S0100000_2.l0).showKeyboard();
        return Unit.INSTANCE;
    }

    public static final Object then$11(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        Function1 function1 = (Function1) aContinuationS658S0100000_2.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        function1.invoke(result);
        return Unit.INSTANCE;
    }

    public static final Object then$12(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        View viewFindViewById = ((OneLineInputDialog) aContinuationS658S0100000_2.l0).findViewById(R.id.hwj);
        if (viewFindViewById != null) {
            viewFindViewById.requestFocus();
            KeyboardUtils.LIZIZ(viewFindViewById);
            return null;
        }
        return null;
    }

    public static final Object then$13(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        View viewFindViewById = ((RemindUserCompleteProfileDialog) aContinuationS658S0100000_2.l0).findViewById(R.id.jcf);
        if (viewFindViewById != null) {
            viewFindViewById.requestFocus();
            KeyboardUtils.LIZIZ(viewFindViewById);
            return null;
        }
        return null;
    }

    public AContinuationS658S0100000_2(Function1 function, int i) {
        this.$t = i;
        switch (i) {
            case 4:
            case 5:
            case 6:
                Intrinsics.checkNotNullParameter(function, "function");
                this.l0 = function;
                break;
            default:
                this.l0 = function;
                break;
        }
    }

    public static final Object then$1(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        ECommerceIMPhotoPreviewActivity eCommerceIMPhotoPreviewActivity = (ECommerceIMPhotoPreviewActivity) aContinuationS658S0100000_2.l0;
        Intent intent = new Intent();
        intent.putExtra("key.media.choose.result", (String) task.getResult());
        eCommerceIMPhotoPreviewActivity.setResult(-1, intent);
        ((ECommerceIMPhotoPreviewActivity) aContinuationS658S0100000_2.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS658S0100000_2 aContinuationS658S0100000_2, Task task) {
        if (((List) task.getResult()).isEmpty()) {
            DuxButton duxButtonWV = ((DownloadingFragment) aContinuationS658S0100000_2.l0).wV();
            if (duxButtonWV != null) {
                duxButtonWV.setVisibility(8);
            }
        } else {
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            DownloadingFragment downloadingFragment = (DownloadingFragment) aContinuationS658S0100000_2.l0;
            for (Aweme aweme : (Iterable) result) {
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                Integer numLJIILLIIL = OfflineActiveDownloadManager.LJIILLIIL(aweme.getAid());
                if (numLJIILLIIL != null && (numLJIILLIIL.intValue() == 2 || numLJIILLIIL.intValue() == 1)) {
                    DuxButton duxButtonWV2 = downloadingFragment.wV();
                    if (duxButtonWV2 != null) {
                        duxButtonWV2.setIconResource(R.drawable.__res_0x7f082de4);
                    }
                    DuxButton duxButtonWV3 = downloadingFragment.wV();
                    if (duxButtonWV3 != null) {
                        duxButtonWV3.setText("全部暂停");
                    }
                    downloadingFragment.g = true;
                } else {
                    DuxButton duxButtonWV4 = downloadingFragment.wV();
                    if (duxButtonWV4 != null) {
                        duxButtonWV4.setIconResource(R.drawable.__res_0x7f082e2b);
                    }
                    DuxButton duxButtonWV5 = downloadingFragment.wV();
                    if (duxButtonWV5 != null) {
                        duxButtonWV5.setText("全部开始");
                    }
                    downloadingFragment.g = false;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
