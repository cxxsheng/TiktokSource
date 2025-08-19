package X;

import android.content.Context;
import android.view.View;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import org.commonmark.node.Node;

/* renamed from: X.1IXW, reason: invalid class name */
/* loaded from: classes50.dex */
public interface C1IXW {
    void LIZ(Context context, Node node);

    void LIZIZ();

    CustomMarkDownInfo getCustomMarkDownInfo();

    View getCustomView();

    boolean getEnableClick();

    boolean getEnableLongClick();

    IMarkdownTextView getTextView();
}
