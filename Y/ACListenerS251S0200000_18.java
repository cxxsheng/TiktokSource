package Y;

import X.AbstractC751550TTi;
import X.C0BSQ;
import X.C0U6A;
import X.C19818512Zg;
import X.C762030To6;
import X.InterfaceC747050TCa;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.social.camera.publish.BottomBarPublishStrategy;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class ACListenerS251S0200000_18 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS251S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    public static final void onClick$2(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) {
        ((DraftAndPublishComponent) aCListenerS251S0200000_18.l0).zI((DraftAndPublishApi.PublishFrom) aCListenerS251S0200000_18.l1);
    }

    public static final void onClick$6(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) {
        ((UnifyEditorConfig) aCListenerS251S0200000_18.l0).LJJJJLL((View) aCListenerS251S0200000_18.l1);
    }

    public static final void onClick$1(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) {
        InterfaceC747050TCa interfaceC747050TCa = (InterfaceC747050TCa) aCListenerS251S0200000_18.l0;
        if (interfaceC747050TCa != null) {
            interfaceC747050TCa.onClick();
        }
        CreativePermissionManager.LJJ((FragmentActivity) aCListenerS251S0200000_18.l1, "storage");
        RecordPermissionMob.LIZJ("unknown");
    }

    public static final void onClick$3(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) {
        BottomBarPublishStrategy bottomBarPublishStrategy = (BottomBarPublishStrategy) aCListenerS251S0200000_18.l0;
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) bottomBarPublishStrategy.g.getValue(bottomBarPublishStrategy, BottomBarPublishStrategy.i[5]);
        if (draftAndPublishApi != null) {
            draftAndPublishApi.zI((DraftAndPublishApi.PublishFrom) aCListenerS251S0200000_18.l1);
        }
    }

    public static final void onClick$4(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) {
        ((CoverEditOperateUIComponent) aCListenerS251S0200000_18.l0).D.setValue(new C762030To6((AspectRatio) aCListenerS251S0200000_18.l1, true));
    }

    public static final void onClick$5(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) {
        CreationData creationData = ((InfiniPixelTemplateComponent) aCListenerS251S0200000_18.l0).getCreationData();
        C0U6A c0u6a = (C0U6A) aCListenerS251S0200000_18.l1;
        NoteMobUtils.LJJLIIIIJ(creationData, "cancel", c0u6a.LIZ, c0u6a.LIZIZ, c0u6a.LIZJ);
    }

    public static final void onClick$0(ACListenerS251S0200000_18 aCListenerS251S0200000_18, DialogInterface dialogInterface, int i) throws JSONException {
        Activity activity;
        WeakReference<Activity> weakReference = ((CheckPointServiceImpl) aCListenerS251S0200000_18.l0).activityRef;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            C0BSQ.LIZ("continue_edit", (AbstractC751550TTi) aCListenerS251S0200000_18.l1);
            C19818512Zg.onEvent(activity.getApplicationContext(), "protect", "record_on");
            ((CheckPointServiceImpl) aCListenerS251S0200000_18.l0).tryStartRestore(activity);
        }
    }
}
