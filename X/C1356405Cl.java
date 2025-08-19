package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.shortvideo.util.MusicUsageUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1356405Cl extends ClickableSpan {
    public final int a;

    public C1356405Cl(int i) {
        this.a = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof TextView) {
            ((TextView) widget).setHighlightColor(0);
        }
        Context context = widget.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MusicUsageUtil.LIZ(context, "post_page");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setColor(this.a);
        ds.setUnderlineText(false);
        ds.setFakeBoldText(true);
    }
}
