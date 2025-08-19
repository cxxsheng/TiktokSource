package com.bytedance.android.livesdk.drawsomething.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class DrawingLine extends Message<DrawingLine, Builder> {
    public static final ProtoAdapter<DrawingLine> ADAPTER = new ProtoAdapter_DrawingLine();
    public static final Long DEFAULT_COLOR = 0L;
    public static final Integer DEFAULT_LINEWIDTH = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer lineWidth;

    @WireField(adapter = "webcast.sei.DrawingPoint#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<DrawingPoint> points;

    public static final class ProtoAdapter_DrawingLine extends ProtoAdapter<DrawingLine> {
        public ProtoAdapter_DrawingLine() {
            super(FieldEncoding.LENGTH_DELIMITED, DrawingLine.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DrawingLine redact(DrawingLine drawingLine) {
            Builder builderNewBuilder = drawingLine.newBuilder();
            Internal.redactElements(builderNewBuilder.points, DrawingPoint.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DrawingLine drawingLine) {
            int iEncodedSizeWithTag;
            int iEncodedSizeWithTag2 = DrawingPoint.ADAPTER.asRepeated().encodedSizeWithTag(1, drawingLine.points);
            Long l = drawingLine.color;
            int iEncodedSizeWithTag3 = 0;
            if (l != null) {
                iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(2, l);
            } else {
                iEncodedSizeWithTag = 0;
            }
            int i = iEncodedSizeWithTag2 + iEncodedSizeWithTag;
            Integer num = drawingLine.lineWidth;
            if (num != null) {
                iEncodedSizeWithTag3 = ProtoAdapter.INT32.encodedSizeWithTag(3, num);
            }
            return i + iEncodedSizeWithTag3 + drawingLine.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DrawingLine decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.lineWidth(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.color(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.points.add(DrawingPoint.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DrawingLine drawingLine) {
            DrawingPoint.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, drawingLine.points);
            Long l = drawingLine.color;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, l);
            }
            Integer num = drawingLine.lineWidth;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num);
            }
            protoWriter.writeBytes(drawingLine.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DrawingLine, Builder> {
        public Long color;
        public Integer lineWidth;
        public List<DrawingPoint> points = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public DrawingLine build() {
            return new DrawingLine(this.points, this.color, this.lineWidth, buildUnknownFields());
        }

        public Builder color(Long l) {
            this.color = l;
            return this;
        }

        public Builder lineWidth(Integer num) {
            this.lineWidth = num;
            return this;
        }

        public Builder points(List<DrawingPoint> list) {
            Internal.checkElementsNotNull(list);
            this.points = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.points = Internal.copyOf("points", this.points);
        builder.color = this.color;
        builder.lineWidth = this.lineWidth;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.points.hashCode()) * 37;
            Long l = this.color;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num = this.lineWidth;
            if (num != null) {
                iHashCode3 = num.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.points.isEmpty()) {
            sb.append(", points=");
            sb.append(this.points);
        }
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        if (this.lineWidth != null) {
            sb.append(", lineWidth=");
            sb.append(this.lineWidth);
        }
        sb.replace(0, 2, "DrawingLine{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DrawingLine)) {
            return false;
        }
        DrawingLine drawingLine = (DrawingLine) obj;
        if (unknownFields().equals(drawingLine.unknownFields()) && this.points.equals(drawingLine.points) && Internal.equals(this.color, drawingLine.color) && Internal.equals(this.lineWidth, drawingLine.lineWidth)) {
            return true;
        }
        return false;
    }

    public DrawingLine(List<DrawingPoint> list, Long l, Integer num) {
        this(list, l, num, ByteString.EMPTY);
    }

    public DrawingLine(List<DrawingPoint> list, Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.points = Internal.immutableCopyOf("points", list);
        this.color = l;
        this.lineWidth = num;
    }
}
