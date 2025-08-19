package X;

import X.C1708580uSD;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import kotlin.Unit;

/* renamed from: X.0uSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1708560uSB<State extends C1708580uSD> {
    ChatListStillServiceLogic getChatStillServiceLogic();

    ViewTreeObserver.OnGlobalLayoutListener getGlobalLayoutListener();

    LiveData<State> getMyState();

    LifecycleOwner getOwner();

    void reset(View view);

    void setGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener);

    Unit setMarginTopForFirstView(RecyclerView recyclerView);
}
