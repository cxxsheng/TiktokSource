package Y;

import X.C2218281Bl9;
import X.C2218311BlC;
import X.C2218641Blj;
import X.C2222081BrH;
import X.InterfaceC2222111BrK;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.livewallpaper.model.LiveWallPaperBean;
import com.ss.android.ugc.aweme.livewallpaper.ui.LiveWallPaperPreviewActivity;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class ACListenerS566S0100000_47 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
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
        }
    }

    public ACListenerS566S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS566S0100000_47 aCListenerS566S0100000_47, DialogInterface dialogInterface, int i) {
        WebView webView;
        IKitViewService kitView;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
        searchSynthesisBulletActivity.getClass();
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.resetTranscodeCache: 1411  tempTranscodeOff = true");
        searchSynthesisBulletActivity.d.LJIIL = true;
        searchSynthesisBulletActivity.d.LJIILL = false;
        String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        C2218311BlC.LJIIIIZZ(curUserId, false);
        C2218311BlC.LJII(curUserId, false);
        ((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).l5();
        SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity2.d;
        c2218281Bl9.LJIILJJIL = false;
        c2218281Bl9.LJIJJLI = true;
        BulletContainerView bulletContainerView = searchSynthesisBulletActivity2.getBulletContainerView();
        View viewRealView = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.reload();
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
        transcodeDialog.getClass();
        TranscodeDialog.LIZLLL(searchSynthesisBulletActivity3);
        C2218641Blj.LJIIIZ(((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).d.LJIIIZ);
    }

    public static final void onClick$2(ACListenerS566S0100000_47 aCListenerS566S0100000_47, DialogInterface dialogInterface, int i) {
        C2222081BrH c2222081BrH = C2222081BrH.LJFF;
        String id = ((LiveWallPaperPreviewActivity) ((ACListenerS259S0200000_38) aCListenerS566S0100000_47.l0).l1).b.getId();
        if (!CollectionUtils.isEmpty(c2222081BrH.LIZ) && !TextUtils.isEmpty(id)) {
            Iterator<LiveWallPaperBean> it = c2222081BrH.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LiveWallPaperBean next = it.next();
                if (id.equals(next.getId())) {
                    Task.callInBackground(new ACallableS433S0100000_47(next, 11));
                    it.remove();
                    InterfaceC2222111BrK interfaceC2222111BrK = c2222081BrH.LIZJ;
                    if (interfaceC2222111BrK != null) {
                        interfaceC2222111BrK.LJ(GsonProtectorUtils.toJson(c2222081BrH.LIZIZ, c2222081BrH.LIZ));
                    }
                }
            }
        }
        ((LiveWallPaperPreviewActivity) ((ACListenerS259S0200000_38) aCListenerS566S0100000_47.l0).l1).finish();
    }

    public static final void onClick$1(ACListenerS566S0100000_47 aCListenerS566S0100000_47, DialogInterface dialogInterface, int i) {
        WebView webView;
        IKitViewService kitView;
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.showNovelConfirmDialog: 1393  tempTranscodeOff = true");
        ((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).d.LJIIL = true;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        c2218281Bl9.LJIILL = false;
        c2218281Bl9.LJIJJLI = true;
        String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        C2218311BlC.LJIIIIZZ(curUserId, false);
        String curUserId2 = ((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        C2218311BlC.LJI(curUserId2, false);
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).o4();
        if (searchNovelHelperO4 != null) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
            searchNovelHelperO4.LJIIJ(searchSynthesisBulletActivity2, searchSynthesisBulletActivity2.k);
            searchNovelHelperO4.LJ = "no_init";
        }
        ((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).l5();
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
        searchSynthesisBulletActivity3.d.LJIILJJIL = false;
        BulletContainerView bulletContainerView = searchSynthesisBulletActivity3.getBulletContainerView();
        View viewRealView = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.reload();
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0;
        transcodeDialog.getClass();
        TranscodeDialog.LIZLLL(searchSynthesisBulletActivity4);
        C2218641Blj.LJIIIZ(((SearchSynthesisBulletActivity) aCListenerS566S0100000_47.l0).d.LJIIIZ);
    }
}
