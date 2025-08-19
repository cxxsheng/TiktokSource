package X;

import com.bytedance.classroom.classroom_base.router.annotation.RouterIndicator;
import com.bytedance.classroom.classroom_base.router.model.LessonRouterParam;
import com.bytedance.classroom.classroom_base.router.model.PaperEditRouterParam;
import com.bytedance.classroom.classroom_base.router.model.PdfPreviewRouterParam;

/* renamed from: X.0X08, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X08 {

    @RouterIndicator(clazz = LessonRouterParam.class)
    public static final String AUDIO_LESSON = "/audio_lesson";

    @RouterIndicator(clazz = PaperEditRouterParam.class)
    public static final String PAPER_EDIT = "/paper_edit";

    @RouterIndicator(clazz = PdfPreviewRouterParam.class)
    public static final String PDF_PREVIEW = "/pdf_preview";

    @RouterIndicator(clazz = LessonRouterParam.class)
    public static final String VIDEO_LESSON = "/video_lesson";

    static {
        new C0X08();
    }
}
