package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16A8 {
    public static final AnchorIntentionAction LIZ(int i) {
        for (AnchorIntentionAction anchorIntentionAction : AnchorIntentionAction.values()) {
            if (i == anchorIntentionAction.getValue()) {
                return anchorIntentionAction;
            }
        }
        return AnchorIntentionAction.Unknown;
    }

    public static final UrlModel LIZIZ(UrlStruct urlStruct) {
        Intrinsics.checkNotNullParameter(urlStruct, "<this>");
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(urlStruct.getUriImpl());
        urlModel.setUrlList(urlStruct.getUrlListImpl());
        return urlModel;
    }

    public static final void LIZJ(View view, TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (view != null) {
            view.setVisibility(0);
        }
        textView.setVisibility(0);
        textView.setText(str);
    }
}
