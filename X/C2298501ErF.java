package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.larus.business.markdown.api.depend.OnLatexUrlCallBack;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableLoader;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ErF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298501ErF extends AsyncDrawableLoader {
    public Function2<? super String, ? super OnLatexUrlCallBack, Unit> LIZ;

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final void cancel(AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final Drawable placeholder(AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        return null;
    }

    public C2298501ErF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new WeakReference(context);
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final void load(AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Function2<? super String, ? super OnLatexUrlCallBack, Unit> function2 = this.LIZ;
        if (function2 != null) {
            String destination = drawable.getDestination();
            Intrinsics.checkNotNullExpressionValue(destination, "drawable.destination");
            function2.invoke(destination, new OnLatexUrlCallBack() { // from class: X.1ErG
            });
        }
    }
}
