package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576510McY extends SireCellNewStyleWithTextAndIcon implements ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public boolean f1804m;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.f1804m = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleOwner lifecycleOwnerInSire;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (lifecycleOwnerInSire = interfaceC576170Mc0.getLifecycleOwnerInSire()) != null) {
            lifecycleOwnerInSire.getLifecycle().removeObserver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent] */
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        long refMsgId;
        if (this.f1804m) {
            ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(this.f, ListLogicApi.class, RipsScene.ChatRoom);
            if (listLogicApi instanceof ChatListLogic) {
                InterfaceC1714880ucN dspMusicStateManager = ((ChatListLogic) listLogicApi).getDspMusicStateManager();
                RefMsgHint refMsgHint = this.g;
                long refMsgId2 = 0;
                if (refMsgHint != null) {
                    refMsgId = refMsgHint.getRefMsgId();
                } else {
                    refMsgId = 0;
                }
                RefMsgHint refMsgHint2 = this.g;
                DspMusicContent dspMusicContent = null;
                if (refMsgHint2 != null) {
                    ?? refMsgContent = refMsgHint2.getRefMsgContent();
                    if (refMsgContent instanceof DspMusicContent) {
                        dspMusicContent = refMsgContent;
                    }
                    dspMusicContent = dspMusicContent;
                }
                if (dspMusicStateManager.LIZJ(refMsgId, dspMusicContent)) {
                    RefMsgHint refMsgHint3 = this.g;
                    if (refMsgHint3 != null) {
                        refMsgId2 = refMsgHint3.getRefMsgId();
                    }
                    dspMusicStateManager.LIZIZ(refMsgId2);
                }
            }
            this.f1804m = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
    public final UrlModel LJJIII(RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        BaseContent refMsgContent = refHint.getRefMsgContent();
        if (!(refMsgContent instanceof DspMusicContent)) {
            refMsgContent = null;
        }
        DspMusicContent dspMusicContent = (DspMusicContent) refMsgContent;
        if (dspMusicContent == null) {
            return null;
        }
        return dspMusicContent.getCoverUrlModel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576510McY(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c59);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon, X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        LifecycleOwner lifecycleOwnerInSire;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        super.LIZ(refMsgHint, c1702080uHj);
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (lifecycleOwnerInSire = interfaceC576170Mc0.getLifecycleOwnerInSire()) != null) {
            lifecycleOwnerInSire.getLifecycle().addObserver(this);
        }
    }
}
