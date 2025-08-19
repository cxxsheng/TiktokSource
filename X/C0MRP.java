package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.abtest.IMDynamicMessageTrackSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.components.common.notice.GroupFirstInNoticeComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MRP, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MRP extends C0MRQ {
    public CharSequence a;
    public String b;
    public SystemContent.Key c;
    public final int d;
    public Function1<? super SystemContent.Key, Unit> e;

    public void LIZ(View widget, SystemContent.Key key) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setColor(this.d);
        ds.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Message message;
        Bundle bundle;
        FragmentActivity fragmentActivity;
        C1719280ujT c1719280ujTLIZ;
        GroupFirstInNoticeComponent groupFirstInNoticeComponent;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof TextView) {
            ((TextView) widget).setHighlightColor(0);
        }
        SystemContent.Key key = this.c;
        if (key == null) {
            C559630LqQ.LJI(new NullPointerException("key null"), false, false, 14);
            return;
        }
        Context context = widget.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Serializable serializable = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c1719280ujTLIZ = C1711330uWe.LIZ(fragmentActivity)) != null && (groupFirstInNoticeComponent = (GroupFirstInNoticeComponent) c1719280ujTLIZ.LJIILJJIL(GroupFirstInNoticeComponent.class)) != null) {
            Iterator it = ((HashSet) groupFirstInNoticeComponent.i.getValue()).iterator();
            while (it.hasNext()) {
                AbstractC572210MPo abstractC572210MPo = (AbstractC572210MPo) it.next();
                if (Intrinsics.areEqual(abstractC572210MPo.LIZLLL(key, fragmentActivity), Boolean.TRUE)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("match notice ");
                    sb.append(abstractC572210MPo.LIZ());
                    IMLog.i(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("notice onKeyClick ");
                    sb2.append(abstractC572210MPo.LIZ());
                    IMLog.i(StringBuilderCache.release(sb2));
                    abstractC572210MPo.LJ(key, fragmentActivity);
                    KeyboardUtils.dismissKeyboard(widget);
                    return;
                }
            }
        }
        LIZ(widget, key);
        if (IMDynamicMessageTrackSettings.LIZ()) {
            try {
                Object tag = widget.getTag();
                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                    serializable = bundle.getSerializable("msg");
                }
                if ((serializable instanceof Message) && (message = (Message) serializable) != null) {
                    C1854630yFm.LJ(Boolean.TRUE, key.getKey(), message);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.ut.bas111", "mdymecl", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.MOB, "mob dynamic message span click error", th);
            }
        }
        Function1<? super SystemContent.Key, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(key);
        }
    }

    public C0MRP(int i, String uid, String secUid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.d = i;
        this.a = uid;
        this.b = secUid;
    }
}
