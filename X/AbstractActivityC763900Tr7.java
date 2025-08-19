package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterVideoDownLoadComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import java.util.Iterator;

/* renamed from: X.0Tr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractActivityC763900Tr7 extends AbstractActivityC706820RhF {
    public final C763960TrD j;
    public final Intent k;
    public ChapterVideoDownLoadComponent l;

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    public abstract boolean w4();

    @Override // X.AbstractActivityC706820RhF
    public final boolean t4() {
        return SmartChapterAsyncV2Experiment.LIZ();
    }

    @Override // X.AbstractActivityC706820RhF
    public final int getBgColor() {
        if (w4()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060523);
        }
        return 0;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.cha3.VideoChapterActivity", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_VideoChapterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final Intent v4() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.k.getExtras() != null) {
            return this.k;
        }
        return getIntent();
    }

    public AbstractActivityC763900Tr7() {
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJFF(C715230Ruo.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEEditorJni");
        this.j = new C763960TrD();
        this.k = new Intent();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Iterator<InterfaceC763910Tr8> it = this.j.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().onBackPressed()) {
                return;
            }
        }
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null) {
            ((InterfaceC763980TrF) objectContainerLJII.LJII(null, InterfaceC763980TrF.class)).onCancel();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(1:8)|9|(1:11)|12|(1:14)(1:100)|15|(1:17)(1:99)|18|(1:20)(1:98)|21|(1:23)(1:97)|24|(1:26)(1:96)|(1:28)(1:(5:87|(1:89)(1:95)|90|(1:92)(1:94)|93)(3:103|106|107))|29|(1:33)|34|(8:36|(1:38)|39|(16:41|(1:47)|48|(1:50)|51|(1:53)|54|(1:56)|57|(1:59)|60|(1:62)|63|(2:85|72)(5:67|(1:69)|70|(0)|72)|106|107)|73|(3:75|(2:77|(1:79)(1:101))(2:81|(1:83)(1:84))|80)(0)|106|107)|108|102|106|107) */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0247, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0248, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.sho.edi.cha3.VideoChapterActivity", "initRootScene", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ea  */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractActivityC763900Tr7.onCreate(android.os.Bundle):void");
    }
}
