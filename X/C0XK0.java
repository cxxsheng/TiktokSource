package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryPublishManager;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0XK0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XK0 extends Fragment implements SceneInterface {
    public SmartImageView c;
    public CircularProgressView d;
    public TextView e;
    public FragmentManager f;
    public String g;
    public boolean h;
    public IMomentPublishModel j;
    public boolean k;
    public Job l;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/aggregation/story/detailfeed/ui/StoryPublishDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StoryPublishDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        if (this.f == null) {
            this.f = getFragmentManager();
        }
        FragmentManager fragmentManager = this.f;
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        super.onDestroy();
    }

    public final void hide() {
        Job job;
        if (this.f == null) {
            this.f = getFragmentManager();
        }
        FragmentManager fragmentManager = this.f;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.hide(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Job job2 = this.l;
        if (job2 != null && !job2.isCompleted() && (job = this.l) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.k = false;
    }

    public final void showCover() {
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        IMomentPublishModel iMomentPublishModel = this.j;
        String str = "";
        if (iMomentPublishModel == null) {
            StoryPublishManager storyPublishManager = StoryPublishManager.LJ;
            String str2 = this.g;
            if (str2 == null) {
                str2 = "";
            }
            storyPublishManager.getClass();
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId == null) {
                curUserId = "";
            }
            if (storyPublishManager.LIZLLL.containsKey(curUserId)) {
                Map linkedHashMap = (Map) ((LinkedHashMap) storyPublishManager.LIZLLL).get(curUserId);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                if (linkedHashMap.isEmpty() || (iMomentPublishModel = (IMomentPublishModel) linkedHashMap.get(str2)) == null) {
                    return;
                }
            } else {
                return;
            }
        }
        String filePath = iMomentPublishModel.getFilePath();
        if (filePath != null) {
            str = filePath;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.fromFile(new File(str)));
        lightenImageRequestBuilderLIZJ.into(this.c);
        lightenImageRequestBuilderLIZJ.display();
        this.j = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("publish_id")) == null) {
            string = "";
        }
        this.g = string;
    }

    public final void updateProgress(int i) {
        CircularProgressView circularProgressView = this.d;
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
            TextView textView = this.e;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView.setText(StringBuilderCache.release(sb));
            }
        }
    }

    public final void uV(FragmentManager manager, IMomentPublishModel iMomentPublishModel) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f = manager;
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        if (!this.h) {
            this.h = true;
            if (fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.add(R.id.y_v_res_0x7f0aa512, this, "story_publish_dialog");
            }
            if (!isVisible()) {
                if (fragmentTransactionBeginTransaction != null) {
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
            this.k = true;
        }
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.show(this);
        }
        if (iMomentPublishModel != null) {
            this.j = iMomentPublishModel;
            showCover();
        }
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.k = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.onViewCreated(r7, r8)
            r0 = 2131365541(0x7f0a0ea5, float:1.835095E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            r6.c = r0
            r0 = 2131372063(0x7f0a281f, float:1.8364178E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.view.ViewStub r0 = (android.view.ViewStub) r0
            r2 = 0
            if (r0 == 0) goto L90
            android.view.View r3 = r0.inflate()
        L23:
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8d
            if (r3 == 0) goto L8e
            r0 = 2131379986(0x7f0a4712, float:1.8380248E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            com.ss.android.ugc.aweme.base.widget.CircularProgressView r1 = (com.ss.android.ugc.aweme.base.widget.CircularProgressView) r1
        L32:
            r6.d = r1
            if (r1 == 0) goto L3a
            r0 = 0
            r1.setIndeterminate(r0)
        L3a:
            if (r3 == 0) goto L8b
            r0 = 2131390702(0x7f0a70ee, float:1.8401983E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L45:
            r6.e = r0
            if (r3 == 0) goto L4f
            r0 = 2131397880(0x7f0a8cf8, float:1.8416542E38)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L4f:
            r6.showCover()
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.ui.StoryPublishDialogFragment$progressCoroutine$1 r0 = new com.ss.android.ugc.aweme.aggregation.story.detailfeed.ui.StoryPublishDialogFragment$progressCoroutine$1
            r0.<init>(r2)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.flow(r0)
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.flowOn(r1, r0)
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.ui.StoryPublishDialogFragment$progressCoroutine$2 r0 = new com.ss.android.ugc.aweme.aggregation.story.detailfeed.ui.StoryPublishDialogFragment$progressCoroutine$2
            r0.<init>(r6, r2)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.onEach(r1, r0)
            androidx.lifecycle.LifecycleCoroutineScope r0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r6)
            kotlinx.coroutines.flow.FlowKt.launchIn(r1, r0)
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r1 = 0
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.ui.StoryPublishDialogFragment$progressLongLimitCoroutine$1 r3 = new com.ss.android.ugc.aweme.aggregation.story.detailfeed.ui.StoryPublishDialogFragment$progressLongLimitCoroutine$1
            r3.<init>(r6, r2)
            r4 = 3
            r2 = r1
            r5 = r1
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            r6.l = r0
            return
        L8b:
            r0 = r2
            goto L45
        L8d:
            r3 = r2
        L8e:
            r1 = r2
            goto L32
        L90:
            r3 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XK0.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d104f, viewGroup, false);
    }
}
